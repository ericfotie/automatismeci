package dev.monitoringservice.dto;

import java.time.LocalDateTime;

public record ProjectEvent(
        Long projectId,
        Long devisId,
        String projectTitle,
        String clientEmail,
        String status, // ex: STARTED, IN_PROGRESS, COMPLETED
        LocalDateTime updatedAt
) {
}
