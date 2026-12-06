package net.sdia.inventoryservice.query.handlers;

import net.sdia.inventoryservice.query.entities.Product;
import net.sdia.inventoryservice.query.queries.GetProductById;
import net.sdia.inventoryservice.query.repositories.ProductRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

@Service
public class ProductQueryHandler {
    private final ProductRepository productRepository;

    public ProductQueryHandler(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @QueryHandler
    public Product on(GetProductById query) {
        return productRepository.findById(query.id()).orElse(null);
    }
}
