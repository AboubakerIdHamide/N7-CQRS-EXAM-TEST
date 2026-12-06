package net.sdia.orderservice.command.controllers;

import net.sdia.orderservice.command.commands.CreateOrderCommand;
import net.sdia.orderservice.command.dto.CreateOrderLineRequest;
import net.sdia.orderservice.command.dto.CreateOrderRequest;
import net.sdia.orderservice.command.model.OrderLineData;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/command/orders")
@CrossOrigin("*")
public class OrderCommandController {
    private final CommandGateway commandGateway;

    public OrderCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping
    public CompletableFuture<String> createOrder(@RequestBody CreateOrderRequest request) {
        String orderId = UUID.randomUUID().toString();
        List<OrderLineData> orderLines = request.orderLines().stream()
                .map(this::toOrderLine)
                .toList();

        return commandGateway.send(new CreateOrderCommand(
                orderId,
                request.customerId(),
                request.orderDate(),
                request.deliveryDate(),
                request.deliveryAddress(),
                orderLines
        )).thenApply(ignored -> orderId);
    }

    private OrderLineData toOrderLine(CreateOrderLineRequest request) {
        return new OrderLineData(
                UUID.randomUUID().toString(),
                request.productId(),
                request.quantity(),
                request.unitPrice(),
                request.discount()
        );
    }
}
