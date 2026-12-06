package net.sdia.customerservice.command.aggregates;

import net.sdia.customerservice.command.commands.CreateCustomerCommand;
import net.sdia.customerservice.command.events.CustomerCreatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class CustomerAggregate {
    @AggregateIdentifier
    String id;
    String name;
    String address;
    String email;
    String phone;

    CustomerAggregate(){}

    @CommandHandler
    public CustomerAggregate(CreateCustomerCommand command) {
        AggregateLifecycle.apply(new CustomerCreatedEvent(
                command.id(),
                command.name(),
                command.address(),
                command.email(),
                command.phone()
        ));
    }

    @EventSourcingHandler
    public void on(CustomerCreatedEvent event) {
        id = event.id();
        name = event.name();
        address = event.address();
        email = event.email();
        phone = event.phone();
    }
}
