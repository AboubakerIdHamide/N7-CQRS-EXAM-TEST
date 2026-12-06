package net.sdia.customerservice.command.controllers;

import net.sdia.customerservice.command.commands.CreateCustomerCommand;
import net.sdia.customerservice.command.dto.CreateCustomerRequest;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/command/customers")
@CrossOrigin("*")
public class CustomerController {
    private final CommandGateway commandGateway;

    public CustomerController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping()
    public CompletableFuture<String> createCustomer(@RequestBody CreateCustomerRequest request) {
        String id = UUID.randomUUID().toString();
        return commandGateway.send(new CreateCustomerCommand(
                id,
                request.name(),
                request.address(),
                request.email(),
                request.phone()
        )).thenApply(ignored -> id);
    }
}
