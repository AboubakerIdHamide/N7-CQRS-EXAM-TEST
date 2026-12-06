package net.sdia.orderservice.query.handlers;

import net.sdia.orderservice.query.entities.OrderProjection;
import net.sdia.orderservice.query.queries.GetOrderById;
import net.sdia.orderservice.query.repositories.OrderRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

@Service
public class OrderQueryHandler {
    private final OrderRepository orderRepository;

    public OrderQueryHandler(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @QueryHandler
    public OrderProjection on(GetOrderById query) {
        return orderRepository.findById(query.id()).orElse(null);
    }
}
