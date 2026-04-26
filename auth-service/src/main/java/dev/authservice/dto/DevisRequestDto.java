package dev.authservice.dto;

import dev.authservice.Model.Devis;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DevisRequestDto(
        @NotNull(message = "L'ID du client est obligatoire")
        Long clientId,

        @NotBlank(message = "Le titre de votre besoin est requis")
        String titreBesoin,

        @NotBlank(message = "Veuillez fournir une description détaillée")
        String descriptionDetaillee,

        @NotBlank(message = "La localisation du chantier est obligatoire")
        String localisationChantier,

        @NotNull(message = "Le type de travaux doit être spécifié")
        Devis.TypeTravaux typeTravaux,

        @Min(value = 0, message = "Le budget ne peut pas être négatif")
        Double budgetEstimatifClient,

        String documentPlanUrl
) {
}