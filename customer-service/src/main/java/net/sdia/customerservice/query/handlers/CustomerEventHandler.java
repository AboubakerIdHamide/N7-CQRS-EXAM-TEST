package net.sdia.customerservice.query.handlers;

import net.sdia.customerservice.command.events.CustomerCreatedEvent;
import net.sdia.customerservice.query.entities.Customer;
import net.sdia.customerservice.query.repositories.CustomerRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.springframework.stereotype.Service;

@Service
public class CustomerEventHandler {
    private final CustomerRepository customerRepository;

    public CustomerEventHandler(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @EventHandler
    public void on(CustomerCreatedEvent event, EventMessage<?> message) {
        Customer customer = Customer.builder()
                .id(event.id())
                .name(event.name())
                .email(event.email())
                .address(event.address())
                .phone(event.phone())
                .build();
        customerRepository.save(customer);
    }
}
