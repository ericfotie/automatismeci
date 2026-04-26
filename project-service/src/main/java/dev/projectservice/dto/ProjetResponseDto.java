package dev.projectservice.dto;

import dev.projectservice.Model.Projet;

import java.time.LocalDate;
import java.util.List;

public record ProjetResponseDto(
        Long id,
        String titre,
        String description,
        String localisation,
        Long devisId,
        String clientEmail,
        Projet.TypeProjet typeProjet,
        Projet.StatutProjet statut,
        Double budgetEstime,
        LocalDate dateDebut,
        LocalDate dateFin,
        String imagePrincipaleUrl,
        List<String> galerieImagesUrls
) {
}
