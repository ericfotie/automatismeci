package dev.authservice.dto;

import dev.authservice.Model.Devis;

import java.time.LocalDateTime;

public record DevisResponseDto(
        Long id,
        Long clientId,
        String titreBesoin,
        String descriptionDetaillee,
        String localisationChantier,
        Devis.TypeTravaux typeTravaux,
        Devis.StatutDevis statut,
        Double budgetEstimatifClient,
        Double montantProposeIngenieur,
        LocalDateTime dateDemande,
        LocalDateTime dateDerniereModification,
        String documentPlanUrl
) {
}
