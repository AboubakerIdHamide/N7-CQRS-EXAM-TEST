package net.sdia.orderservice.command.model;

public record OrderLineData(
        String id,
        String productId,
        int quantity,
        double unitPrice,
        double discount
) {
}
