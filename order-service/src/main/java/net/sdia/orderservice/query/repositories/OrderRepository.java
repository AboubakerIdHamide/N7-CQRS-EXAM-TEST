package net.sdia.orderservice.query.repositories;

import net.sdia.orderservice.query.entities.OrderProjection;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<OrderProjection, String> {
}
