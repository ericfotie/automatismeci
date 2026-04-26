package dev.notificationservice.dto;

import dev.notificationservice.Model.Notification.TypeNotification;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record NotificationRequestDto(
        @NotNull(message = "L'ID du destinataire est obligatoire")
        Long userId,

        @NotBlank(message = "Le titre de la notification est requis")
        String titre,

        @NotBlank(message = "Le message ne peut pas être vide")
        String message,

        @NotNull(message = "Le type de notification est obligatoire")
        TypeNotification type,


        String emailDestinataire
) {
}