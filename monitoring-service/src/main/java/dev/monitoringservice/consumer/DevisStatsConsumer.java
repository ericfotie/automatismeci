package dev.monitoringservice.consumer;

import dev.monitoringservice.dto.ProjectEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicLong;

@Service
@Slf4j
public class DevisStatsConsumer {

    // Compteur pour suivre le volume d'activité
    private final AtomicLong totalProjetsTraites = new AtomicLong(0);

    // Note : Si tu veux compter les devis, assure-toi que le topic est bien celui
    // où circulent les événements de création de devis.
    // Ici, on écoute "project-topic" car tu utilises ProjectEvent.
    @KafkaListener(topics = "project-topic", groupId = "monitoring-stats-group")
    public void listenDevisCreation(ProjectEvent event) {
        // Incrémentation
        long currentCount = totalProjetsTraites.incrementAndGet();

        log.info("📊 [MONITORING] Événement projet reçu ! Total traité : {}", currentCount);

        // CORRECTION : Utilisation des bons getters du Record ProjectEvent
        log.info("Détails : Projet ID #{} lié au Devis #{} - Titre: {}",
                event.projectId(),
                event.devisId(),
                event.projectTitle());
    }

    public long getTotalCount() {
        return totalProjetsTraites.get();
    }
}