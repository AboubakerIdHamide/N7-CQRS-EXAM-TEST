package net.sdia.orderservice.command.events;

import net.sdia.orderservice.command.enums.OrderStatus;
import net.sdia.orderservice.command.model.OrderLineData;

import java.time.LocalDate;
import java.util.List;

public record OrderCreatedEvent(
        String id,
        String customerId,
        LocalDate orderDate,
        LocalDate deliveryDate,
        String deliveryAddress,
        OrderStatus status,
        List<OrderLineData> orderLines
) {
}
