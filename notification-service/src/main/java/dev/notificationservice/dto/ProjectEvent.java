package dev.notificationservice.dto;

import java.time.LocalDateTime;

public record ProjectEvent(
        Long projectId,
        Long devisId,
        String projectTitle,
        String clientEmail,
        String status,
        LocalDateTime updatedAt
) {
}
