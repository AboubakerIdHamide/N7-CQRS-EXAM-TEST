package net.sdia.customerservice.command.dto;

public record CreateCustomerRequest(
        String name, String address, String email,
        String phone
) {
}
