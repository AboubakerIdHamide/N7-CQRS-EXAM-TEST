package net.sdia.orderservice.command.commands;

import net.sdia.orderservice.command.model.OrderLineData;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.LocalDate;
import java.util.List;

public record CreateOrderCommand(
        @TargetAggregateIdentifier String id,
        String customerId,
        LocalDate orderDate,
        LocalDate deliveryDate,
        String deliveryAddress,
        List<OrderLineData> orderLines
) {
}
