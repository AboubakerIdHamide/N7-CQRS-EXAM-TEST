package net.sdia.inventoryservice.command.dto;

import net.sdia.inventoryservice.command.enums.ProductStatus;

public record CreateProductRequest(
        String name,
        double price,
        int quantity,
        String categoryId,
        ProductStatus status
) {
}
