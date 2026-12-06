package net.sdia.inventoryservice.query.controllers;

import net.sdia.inventoryservice.query.entities.Product;
import net.sdia.inventoryservice.query.queries.GetProductById;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/products")
@CrossOrigin("*")
public class ProductQueryController {
    private final QueryGateway queryGateway;

    public ProductQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping("/{productId}")
    public CompletableFuture<Product> getProduct(@PathVariable String productId) {
        return queryGateway.query(
                new GetProductById(productId),
                ResponseTypes.instanceOf(Product.class)
        );
    }
}
