package net.sdia.orderservice.query.controllers;

import net.sdia.orderservice.query.entities.OrderProjection;
import net.sdia.orderservice.query.queries.GetOrderById;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/orders")
@CrossOrigin("*")
public class OrderQueryController {
    private final QueryGateway queryGateway;

    public OrderQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping("/{orderId}")
    public CompletableFuture<OrderProjection> getOrder(@PathVariable String orderId) {
        return queryGateway.query(
                new GetOrderById(orderId),
                ResponseTypes.instanceOf(OrderProjection.class)
        );
    }
}
