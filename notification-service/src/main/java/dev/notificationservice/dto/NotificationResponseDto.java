package dev.notificationservice.dto;

import dev.notificationservice.Model.Notification.TypeNotification;
import java.time.LocalDateTime;

public record NotificationResponseDto(
        Long id,
        Long userId,
        String titre,
        String message,
        TypeNotification type,
        LocalDateTime dateEnvoi,
        boolean lu
) {
}