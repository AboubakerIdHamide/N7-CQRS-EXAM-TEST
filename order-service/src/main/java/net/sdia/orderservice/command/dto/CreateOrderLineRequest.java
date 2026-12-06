package net.sdia.orderservice.command.dto;

public record CreateOrderLineRequest(
        String productId,
        int quantity,
        double unitPrice,
        double discount
) {
}
