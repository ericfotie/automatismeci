package dev.projectservice.Mapper;

import dev.projectservice.Model.Projet;
import dev.projectservice.dto.ProjetRequestDto;
import dev.projectservice.dto.ProjetResponseDto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

@Component
public class ProjetMapper {

    public ProjetResponseDto toResponseDto(Projet projet) {
        if (projet == null) return null;

        // Respect strict de l'ordre des champs du Record ProjetResponseDto
        return new ProjetResponseDto(
                projet.getId(),
                projet.getTitre(),
                projet.getDescription(),
                projet.getLocalisation(),
                projet.getDevisId(),    // Placé selon ton record
                projet.getClientEmail(), // Placé selon ton record
                projet.getTypeProjet(),
                projet.getStatut(),
                projet.getBudgetEstime(),
                projet.getDateDebut(),
                projet.getDateFin(),
                projet.getImagePrincipaleUrl(),
                projet.getGalerieImagesUrls() != null ? new ArrayList<>(projet.getGalerieImagesUrls()) : new ArrayList<>()
        );
    }

    public Projet toEntity(ProjetRequestDto dto) {
        if (dto == null) return null;

        return Projet.builder()
                .devisId(dto.devisId())
                .clientEmail(dto.clientEmail())
                .titre(dto.titre())
                .description(dto.description())
                .localisation(dto.localisation())
                .typeProjet(dto.typeProjet())
                .statut(dto.statut())
                .budgetEstime(dto.budgetEstime())
                .dateDebut(dto.dateDebut())
                .dateFin(dto.dateFin())
                .imagePrincipaleUrl(dto.imagePrincipaleUrl())
                .galerieImagesUrls(dto.galerieImagesUrls() != null ? new ArrayList<>(dto.galerieImagesUrls()) : new ArrayList<>())
                .build();
    }

    public void updateProjetFromDto(Projet projet, ProjetRequestDto dto) {
        if (dto == null || projet == null) return;

        if (dto.devisId() != null) projet.setDevisId(dto.devisId());
        if (dto.clientEmail() != null) projet.setClientEmail(dto.clientEmail());
        if (dto.titre() != null) projet.setTitre(dto.titre());
        if (dto.description() != null) projet.setDescription(dto.description());
        if (dto.localisation() != null) projet.setLocalisation(dto.localisation());
        if (dto.typeProjet() != null) projet.setTypeProjet(dto.typeProjet());
        if (dto.statut() != null) projet.setStatut(dto.statut());
        if (dto.budgetEstime() != null) projet.setBudgetEstime(dto.budgetEstime());
        if (dto.dateDebut() != null) projet.setDateDebut(dto.dateDebut());
        if (dto.dateFin() != null) projet.setDateFin(dto.dateFin());
        if (dto.imagePrincipaleUrl() != null) projet.setImagePrincipaleUrl(dto.imagePrincipaleUrl());

        if (dto.galerieImagesUrls() != null) {
            projet.setGalerieImagesUrls(new ArrayList<>(dto.galerieImagesUrls()));
        }
    }
}