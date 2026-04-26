package dev.projectservice.producer;

import dev.projectservice.dto.ProjectEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j // Pour l'utilisation de log.info
public class ProjectProducer {

    // KafkaTemplate est l'outil Spring qui gère la connexion et l'envoi
    private final KafkaTemplate<String, ProjectEvent> kafkaTemplate;

    // Nom du topic centralisé
    private static final String TOPIC = "project-topic";

    public ProjectProducer(KafkaTemplate<String, ProjectEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void emitProjectEvent(ProjectEvent event) {
        log.info("Émission d'un événement pour le projet {} (Statut: {})",
                event.projectId(), event.status());


        kafkaTemplate.send(TOPIC, String.valueOf(event.projectId()), event);
    }
}