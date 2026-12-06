package net.sdia.inventoryservice.query.handlers;

import net.sdia.inventoryservice.command.events.ProductCreatedEvent;
import net.sdia.inventoryservice.query.entities.Product;
import net.sdia.inventoryservice.query.repositories.ProductRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;

@Service
public class ProductEventHandler {
    private final ProductRepository productRepository;

    public ProductEventHandler(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @EventHandler
    public void on(ProductCreatedEvent event) {
        Product product = Product.builder()
                .id(event.id())
                .name(event.name())
                .price(event.price())
                .quantity(event.quantity())
                .categoryId(event.categoryId())
                .status(event.status())
                .build();
        productRepository.save(product);
    }
}
