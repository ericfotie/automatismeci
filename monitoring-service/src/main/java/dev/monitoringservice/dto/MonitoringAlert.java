package dev.monitoringservice.dto;

import java.time.LocalDateTime;

public record MonitoringAlert(
        String serviceName,
        String status,    // ex: UP, DOWN, OVERLOADED
        String message,
        LocalDateTime timestamp
) {
}
