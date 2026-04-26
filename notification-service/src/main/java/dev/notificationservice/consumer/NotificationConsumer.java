package dev.notificationservice.consumer;

import dev.notificationservice.dto.MonitoringAlert;
import dev.notificationservice.dto.ProjectEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class NotificationConsumer {
    @KafkaListener(topics = "project-topic", groupId = "notification-group")
    public void consumeProjectEvent(ProjectEvent event) {
        log.info("🔔 Notification Projet : Le projet '{}' est passé au statut {}",
                event.projectTitle(), event.status());

        // Logique : Envoyer un mail au client (event.clientEmail())
        sendRealEmail(event.clientEmail(),
                "Mise à jour de votre chantier",
                "Votre projet " + event.projectTitle() + " est maintenant : " + event.status());
    }

    /**
     * Consomme les alertes techniques du système
     */
    @KafkaListener(topics = "monitoring-alerts", groupId = "notification-group")
    public void consumeMonitoringAlert(MonitoringAlert alert) {
        log.error("🚨 ALERTE SYSTÈME : Service {} est {}",
                alert.serviceName(), alert.status());

        // Logique : Envoyer une alerte à l'administrateur
        sendRealEmail("admin@tiger-construction.dev",
                "ALERTE CRITIQUE : " + alert.serviceName(),
                alert.message());
    }

    private void sendRealEmail(String to, String subject, String body) {
        // Ici tu injecteras ton JavaMailSender plus tard
        log.info("Simulated Email sent to {}: [{}] {}", to, subject, body);
    }
}
