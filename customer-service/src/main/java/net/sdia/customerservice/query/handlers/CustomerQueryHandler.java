package net.sdia.customerservice.query.handlers;

import net.sdia.customerservice.query.entities.Customer;
import net.sdia.customerservice.query.queries.GetCustomerById;
import net.sdia.customerservice.query.repositories.CustomerRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerQueryHandler {
    private final CustomerRepository customerRepository;

    public CustomerQueryHandler(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @QueryHandler
    public Customer on(GetCustomerById query) {
        return customerRepository.findById(query.id()).orElse(null);
    }
}
