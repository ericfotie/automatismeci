package dev.authservice.consumer;

import dev.authservice.Model.Devis; // Import nécessaire pour l'Enum
import dev.authservice.Repository.DevisRepository;
import dev.authservice.dto.ProjectEvent;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class OrderConsumer {
    private final DevisRepository devisRepository;

    public OrderConsumer(DevisRepository devisRepository) {
        this.devisRepository = devisRepository;
    }

    @KafkaListener(topics = "project-topic", groupId = "order-group")
    @Transactional
    public void handleProjectCreated(ProjectEvent event) {
        log.info("📦 [Order-Service] Réception de l'événement pour le projet ID: {}", event.projectId());

        // On récupère le devis source grâce au devisId envoyé par Kafka
        devisRepository.findById(event.devisId()).ifPresentOrElse(devis -> {

            // Logique métier : Si le projet est démarré, le devis est validé
            if ("STARTED".equals(event.status())) {
                // CORRECTION : Utilisation de l'Enum au lieu de la String
                devis.setStatut(Devis.StatutDevis.TRANSFORME_EN_PROJET);

                devisRepository.save(devis);
                log.info("✅ Devis #{} mis à jour : Statut TRANSFORME_EN_PROJET", event.devisId());
            }

        }, () -> log.error("❌ Devis #{} introuvable en base !", event.devisId()));
    }
}