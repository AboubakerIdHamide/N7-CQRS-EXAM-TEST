package net.sdia.inventoryservice.command.aggregates;

import net.sdia.inventoryservice.command.commands.CreateProductCommand;
import net.sdia.inventoryservice.command.enums.ProductStatus;
import net.sdia.inventoryservice.command.events.ProductCreatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class ProductAggregate {
    @AggregateIdentifier
    private String id;
    private String name;
    private double price;
    private int quantity;
    private String categoryId;
    private ProductStatus status;

    protected ProductAggregate() {
    }

    @CommandHandler
    public ProductAggregate(CreateProductCommand command) {
        if (command.id() == null || command.id().isBlank()) {
            throw new IllegalArgumentException("Product id is required");
        }
        if (command.name() == null || command.name().isBlank()) {
            throw new IllegalArgumentException("Product name is required");
        }
        if (command.categoryId() == null || command.categoryId().isBlank()) {
            throw new IllegalArgumentException("Category id is required");
        }
        if (command.price() < 0) {
            throw new IllegalArgumentException("Product price cannot be negative");
        }
        if (command.quantity() < 0) {
            throw new IllegalArgumentException("Product quantity cannot be negative");
        }
        if (command.status() == null) {
            throw new IllegalArgumentException("Product status is required");
        }

        AggregateLifecycle.apply(new ProductCreatedEvent(
                command.id(),
                command.name(),
                command.price(),
                command.quantity(),
                command.categoryId(),
                command.status()
        ));
    }

    @EventSourcingHandler
    public void on(ProductCreatedEvent event) {
        id = event.id();
        name = event.name();
        price = event.price();
        quantity = event.quantity();
        categoryId = event.categoryId();
        status = event.status();
    }
}
