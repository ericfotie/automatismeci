package dev.notificationservice.Service;

import dev.notificationservice.dto.NotificationRequestDto;
import dev.notificationservice.dto.NotificationResponseDto;

import java.util.List;

public interface NotificationService {

    List<NotificationResponseDto> getNotificationsParUtilisateur(Long userId);


    List<NotificationResponseDto> getNotificationsNonLues(Long userId);


    void marquerCommeLu(Long notificationId);


    void toutMarquerCommeLu(Long userId);

    NotificationResponseDto envoyerNotification(NotificationRequestDto requestDto);


    void envoyerEmail(String destinataire, String sujet, String contenu);


    void envoyerSMS(String numero, String message);



    void purgerAnciennesNotifications(int joursRetention);

}
