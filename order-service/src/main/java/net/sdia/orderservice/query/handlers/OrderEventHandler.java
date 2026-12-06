package net.sdia.orderservice.query.handlers;

import net.sdia.orderservice.command.events.OrderCreatedEvent;
import net.sdia.orderservice.query.entities.OrderLineProjection;
import net.sdia.orderservice.query.entities.OrderProjection;
import net.sdia.orderservice.query.repositories.OrderRepository;
import org.axonframework.eventhandling.EventHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderEventHandler {
    private static final Logger log = LoggerFactory.getLogger(OrderEventHandler.class);
    private static final String ORDER_CREATED_TOPIC = "order-created";

    private final OrderRepository orderRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    public OrderEventHandler(OrderRepository orderRepository, KafkaTemplate<String, String> kafkaTemplate) {
        this.orderRepository = orderRepository;
        this.kafkaTemplate = kafkaTemplate;
    }

    @EventHandler
    public void on(OrderCreatedEvent event) {
        List<OrderLineProjection> lines = event.orderLines().stream()
                .map(line -> new OrderLineProjection(
                        line.id(),
                        line.productId(),
                        line.quantity(),
                        line.unitPrice(),
                        line.discount()
                ))
                .toList();

        OrderProjection projection = OrderProjection.builder()
                .id(event.id())
                .customerId(event.customerId())
                .orderDate(event.orderDate())
                .deliveryDate(event.deliveryDate())
                .deliveryAddress(event.deliveryAddress())
                .status(event.status())
                .orderLines(lines)
                .build();
        orderRepository.save(projection);

        String orderTotal = event.orderLines().stream()
                .map(line -> BigDecimal.valueOf(line.unitPrice())
                        .multiply(BigDecimal.valueOf(line.quantity()))
                        .subtract(BigDecimal.valueOf(line.discount())))
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .toPlainString();

        kafkaTemplate.send(ORDER_CREATED_TOPIC, event.id(), orderTotal)
                .whenComplete((result, error) -> {
                    if (error != null) {
                        log.error("Could not publish order {} to Kafka", event.id(), error);
                    }
                });
    }
}
