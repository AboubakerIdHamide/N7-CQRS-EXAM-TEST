package net.sdia.customerservice.query.controllers;

import net.sdia.customerservice.query.entities.Customer;
import net.sdia.customerservice.query.queries.GetCustomerById;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/customers")
@CrossOrigin("*")
public class CustomerQueryController {
    private final QueryGateway queryGateway;

    public CustomerQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping("/{customerId}")
    public CompletableFuture<Customer> getCustomer(@PathVariable String customerId) {
        return queryGateway.query(new GetCustomerById(customerId),
                ResponseTypes.  instanceOf(Customer.class));
    }
}
