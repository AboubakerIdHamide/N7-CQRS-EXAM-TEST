package net.sdia.inventoryservice.command.controllers;

import net.sdia.inventoryservice.command.commands.CreateProductCommand;
import net.sdia.inventoryservice.command.dto.CreateProductRequest;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/command/products")
@CrossOrigin("*")
public class ProductsController {
    private final CommandGateway commandGateway;

    public ProductsController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping
    public CompletableFuture<String> createProduct(@RequestBody CreateProductRequest request) {
        String id = UUID.randomUUID().toString();
        return commandGateway.send(new CreateProductCommand(
                id,
                request.name(),
                request.price(),
                request.quantity(),
                request.categoryId(),
                request.status()
        )).thenApply(ignored -> id);
    }
}
