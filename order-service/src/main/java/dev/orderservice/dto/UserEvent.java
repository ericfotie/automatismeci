package dev.orderservice.dto;

import lombok.Builder;

@Builder
public record UserEvent(
        Long userId,
        String email,
        String nom,
        String typeEvenement // ex: "INSCRIPTION", "MODIFICATION"
) {
}
