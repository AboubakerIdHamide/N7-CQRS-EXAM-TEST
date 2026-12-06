package net.sdia.inventoryservice.command.commands;

import net.sdia.inventoryservice.command.enums.ProductStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record CreateProductCommand(
        @TargetAggregateIdentifier String id,
        String name,
        double price,
        int quantity,
        String categoryId,
        ProductStatus status
) {
}
