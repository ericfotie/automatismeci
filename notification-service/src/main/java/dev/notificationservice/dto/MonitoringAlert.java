package dev.notificationservice.dto;

import java.time.LocalDateTime;

public record MonitoringAlert(
        String serviceName,
        String status, String message,
        LocalDateTime timestamp
) {
}
