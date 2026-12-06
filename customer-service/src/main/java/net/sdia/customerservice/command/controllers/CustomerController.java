package net.sdia.customerservice.command.controllers;

import net.sdia.customerservice.command.commands.CreateCustomerCommand;
import net.sdia.customerservice.command.dto.CreateCustomerRequest;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/customers")
@CrossOrigin("*")
public class CustomerController {
    private final CommandGateway commandGateway;
    private final EventStore eventStore;

    public CustomerController(CommandGateway commandGateway, EventStore eventStore) {
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }

    @PostMapping("/add")
    public CompletableFuture<String> addAccount(@RequestBody CreateCustomerRequest request) {
        return commandGateway.send(new CreateCustomerCommand(
                UUID.randomUUID().toString(),
                request.name(),
                request.address(),
                request.email(),
                request.phone()
        ));
    }
}
