package dev.projectservice.dto;

import dev.projectservice.Model.Projet.StatutProjet;
import dev.projectservice.Model.Projet.TypeProjet;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.List;

public record ProjetRequestDto(
        @NotBlank(message = "Le titre du projet est obligatoire")
        String titre,

        @NotBlank(message = "La description est obligatoire")
        String description,
        @NotNull(message = "L'ID du devis est obligatoire pour créer un projet")
        Long devisId,

        @NotBlank(message = "L'email du client est requis pour les notifications")
        @Email(message = "Format d'email invalide")
        String clientEmail,
        @NotBlank(message = "La localisation du chantier est obligatoire")
        String localisation,

        @NotNull(message = "Le type de projet est obligatoire")
        TypeProjet typeProjet,

        @NotNull(message = "Le statut actuel est obligatoire")
        StatutProjet statut,

        @Min(value = 0, message = "Le budget ne peut pas être négatif")
        Double budgetEstime,

        LocalDate dateDebut,

        LocalDate dateFin,

        String imagePrincipaleUrl,

        List<String> galerieImagesUrls
) {
}