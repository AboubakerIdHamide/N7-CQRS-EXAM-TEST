package net.sdia.inventoryservice.command.events;

import net.sdia.inventoryservice.command.enums.ProductStatus;

public record ProductCreatedEvent(
        String id,
        String name,
        double price,
        int quantity,
        String categoryId,
        ProductStatus status
){
}
