package net.sdia.orderservice.query.handlers;

import net.sdia.orderservice.command.events.OrderCreatedEvent;
import net.sdia.orderservice.query.entities.OrderLineProjection;
import net.sdia.orderservice.query.entities.OrderProjection;
import net.sdia.orderservice.query.repositories.OrderRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderEventHandler {
    private final OrderRepository orderRepository;

    public OrderEventHandler(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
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
    }
}
