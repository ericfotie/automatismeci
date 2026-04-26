package dev.authservice.Mapper;

import dev.authservice.Model.Devis;
import dev.authservice.dto.DevisRequestDto;
import dev.authservice.dto.DevisResponseDto;
import org.springframework.stereotype.Component;

@Component
public class DevisMapper {


    public DevisResponseDto toResponseDto(Devis devis) {
        if (devis == null) return null;

        return new DevisResponseDto(
                devis.getId(),
                devis.getClientId(),
                devis.getTitreBesoin(),
                devis.getDescriptionDetaillee(),
                devis.getLocalisationChantier(),
                devis.getTypeTravaux(),
                devis.getStatut(),
                devis.getBudgetEstimatifClient(),
                devis.getMontantProposeIngenieur(),
                devis.getDateDemande(),
                devis.getDateDerniereModification(),
                devis.getDocumentPlanUrl()
        );
    }


    public Devis toEntity(DevisRequestDto dto) {
        if (dto == null) return null;

        return Devis.builder()
                .clientId(dto.clientId())
                .titreBesoin(dto.titreBesoin())
                .descriptionDetaillee(dto.descriptionDetaillee())
                .localisationChantier(dto.localisationChantier())
                .typeTravaux(dto.typeTravaux())
                .budgetEstimatifClient(dto.budgetEstimatifClient())
                .documentPlanUrl(dto.documentPlanUrl())
                // Le statut initial (EN_ATTENTE) est géré par @PrePersist dans l'entité
                .build();
    }


    public void updateDevisFromDto(Devis devis, DevisRequestDto dto) {
        if (dto == null || devis == null) return;

        if (dto.titreBesoin() != null) {
            devis.setTitreBesoin(dto.titreBesoin());
        }
        if (dto.descriptionDetaillee() != null) {
            devis.setDescriptionDetaillee(dto.descriptionDetaillee());
        }
        if (dto.localisationChantier() != null) {
            devis.setLocalisationChantier(dto.localisationChantier());
        }
        if (dto.typeTravaux() != null) {
            devis.setTypeTravaux(dto.typeTravaux());
        }
        if (dto.budgetEstimatifClient() != null) {
            devis.setBudgetEstimatifClient(dto.budgetEstimatifClient());
        }
        if (dto.documentPlanUrl() != null) {
            devis.setDocumentPlanUrl(dto.documentPlanUrl());
        }
    }
}