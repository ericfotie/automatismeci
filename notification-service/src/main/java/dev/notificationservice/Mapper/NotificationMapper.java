package dev.notificationservice.Mapper;

import dev.notificationservice.Model.Notification;
import dev.notificationservice.dto.NotificationRequestDto;
import dev.notificationservice.dto.NotificationResponseDto;
import org.springframework.stereotype.Component;

@Component
public class NotificationMapper {

    public NotificationResponseDto toResponseDto(Notification notification) {
        if (notification == null) return null;

        return new NotificationResponseDto(
                notification.getId(),
                notification.getUserId(),
                notification.getTitre(),
                notification.getMessage(),
                notification.getType(),
                notification.getDateEnvoi(),
                notification.isLu()
        );
    }


    public Notification toEntity(NotificationRequestDto dto) {
        if (dto == null) return null;

        return Notification.builder()
                .userId(dto.userId())
                .titre(dto.titre())
                .message(dto.message())
                .type(dto.type())

                .build();
    }


    public void updateNotificationFromDto(Notification notification, NotificationRequestDto dto) {
        if (dto == null || notification == null) return;

        if (dto.titre() != null) {
            notification.setTitre(dto.titre());
        }
        if (dto.message() != null) {
            notification.setMessage(dto.message());
        }
        if (dto.type() != null) {
            notification.setType(dto.type());
        }
        if (dto.userId() != null) {
            notification.setUserId(dto.userId());
        }
    }
}
