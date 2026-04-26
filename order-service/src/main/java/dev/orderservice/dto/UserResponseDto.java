package dev.orderservice.dto;

import java.util.Set;

public record UserResponseDto(
        Long id,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        Set<String> roles
) {
}
