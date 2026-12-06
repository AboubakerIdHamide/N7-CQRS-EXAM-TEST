package net.sdia.orderservice.command.aggregates;

import net.sdia.orderservice.command.commands.CreateOrderCommand;
import net.sdia.orderservice.command.enums.OrderStatus;
import net.sdia.orderservice.command.events.OrderCreatedEvent;
import net.sdia.orderservice.command.model.OrderLineData;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.time.LocalDate;
import java.util.List;

@Aggregate
public class OrderAggregate {
    @AggregateIdentifier
    private String id;
    private String customerId;
    private LocalDate orderDate;
    private LocalDate deliveryDate;
    private String deliveryAddress;
    private OrderStatus status;
    private List<OrderLineData> orderLines;

    protected OrderAggregate() {
    }

    @CommandHandler
    public OrderAggregate(CreateOrderCommand command) {
        validate(command);
        AggregateLifecycle.apply(new OrderCreatedEvent(
                command.id(),
                command.customerId(),
                command.orderDate(),
                command.deliveryDate(),
                command.deliveryAddress(),
                OrderStatus.CREATED,
                List.copyOf(command.orderLines())
        ));
    }

    private void validate(CreateOrderCommand command) {
        if (command.id() == null || command.id().isBlank()) {
            throw new IllegalArgumentException("Order id is required");
        }
        if (command.customerId() == null || command.customerId().isBlank()) {
            throw new IllegalArgumentException("Customer id is required");
        }
        if (command.orderDate() == null || command.deliveryDate() == null) {
            throw new IllegalArgumentException("Order and delivery dates are required");
        }
        if (command.deliveryDate().isBefore(command.orderDate())) {
            throw new IllegalArgumentException("Delivery date cannot be before order date");
        }
        if (command.deliveryAddress() == null || command.deliveryAddress().isBlank()) {
            throw new IllegalArgumentException("Delivery address is required");
        }
        if (command.orderLines() == null || command.orderLines().isEmpty()) {
            throw new IllegalArgumentException("An order must contain at least one line");
        }
        for (OrderLineData line : command.orderLines()) {
            if (line == null || line.id() == null || line.id().isBlank()
                    || line.productId() == null || line.productId().isBlank()) {
                throw new IllegalArgumentException("Each order line needs an id and product id");
            }
            if (line.quantity() <= 0 || line.unitPrice() < 0 || line.discount() < 0) {
                throw new IllegalArgumentException("Order line quantity, price, and discount are invalid");
            }
        }
    }

    @EventSourcingHandler
    public void on(OrderCreatedEvent event) {
        id = event.id();
        customerId = event.customerId();
        orderDate = event.orderDate();
        deliveryDate = event.deliveryDate();
        deliveryAddress = event.deliveryAddress();
        status = event.status();
        orderLines = List.copyOf(event.orderLines());
    }
}
