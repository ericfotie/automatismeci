package dev.notificationservice.Service.ServiceImpl;

import dev.notificationservice.Mapper.NotificationMapper;
import dev.notificationservice.Model.Notification;
import dev.notificationservice.Repository.NotificationRepository;
import dev.notificationservice.Service.NotificationService;
import dev.notificationservice.dto.NotificationRequestDto;
import dev.notificationservice.dto.NotificationResponseDto;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final NotificationMapper notificationMapper;
    private final JavaMailSender mailSender;

    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponseDto> getNotificationsParUtilisateur(Long userId) {
        log.info("Récupération des notifications pour l'utilisateur ID: {}", userId);
        return notificationRepository.findByUserIdOrderByDateEnvoiDesc(userId).stream()
                .map(notificationMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponseDto> getNotificationsNonLues(Long userId) {
        return notificationRepository.findByUserIdAndLuFalseOrderByDateEnvoiDesc(userId).stream()
                .map(notificationMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public void marquerCommeLu(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new EntityNotFoundException("Notification non trouvée avec l'ID: " + notificationId));
        notification.setLu(true);
        notificationRepository.save(notification);
    }

    @Override
    public void toutMarquerCommeLu(Long userId) {
        log.info("Marquage de toutes les notifications comme lues pour l'utilisateur: {}", userId);
        notificationRepository.markAllAsReadForUser(userId);
    }

    @Override
    public NotificationResponseDto envoyerNotification(NotificationRequestDto requestDto) {
        log.info("Traitement d'une nouvelle notification de type {} pour l'utilisateur {}", requestDto.type(), requestDto.userId());

        // 1. Transformation et Persistance (Historique pour l'App)
        Notification notification = notificationMapper.toEntity(requestDto);
        Notification savedNotification = notificationRepository.save(notification);

        // 2. Déclenchement de l'envoi d'Email si présent
        if (requestDto.emailDestinataire() != null && !requestDto.emailDestinataire().isBlank()) {
            envoyerEmail(requestDto.emailDestinataire(), requestDto.titre(), requestDto.message());
        }

        return notificationMapper.toResponseDto(savedNotification);
    }

    @Override
    public void envoyerEmail(String destinataire, String sujet, String contenu) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(destinataire);
            message.setSubject(sujet);
            message.setText(contenu);
            mailSender.send(message);
            log.info("Email envoyé avec succès à : {}", destinataire);
        } catch (Exception e) {
            log.error("Erreur lors de l'envoi de l'email à {} : {}", destinataire, e.getMessage());

        }
    }

    @Override
    public void envoyerSMS(String numero, String message) {
        // Simulation d'intégration (Twilio/Infobip)
        log.info("Envoi de SMS au {} : {}", numero, message);
    }

    @Override
    public void purgerAnciennesNotifications(int joursRetention) {
        LocalDateTime limite = LocalDateTime.now().minusDays(joursRetention);
        log.warn("Purge des notifications antérieures au {}", limite);
        notificationRepository.deleteOldNotifications(limite);
    }
}