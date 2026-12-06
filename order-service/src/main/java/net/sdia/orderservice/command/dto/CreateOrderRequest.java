package net.sdia.orderservice.command.dto;

import java.time.LocalDate;
import java.util.List;

public record CreateOrderRequest(
        String customerId,
        LocalDate orderDate,
        LocalDate deliveryDate,
        String deliveryAddress,
        List<CreateOrderLineRequest> orderLines
) {
}
