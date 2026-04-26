package dev.authservice.Service;

import dev.authservice.Model.Devis;
import dev.authservice.dto.DevisRequestDto;
import dev.authservice.dto.DevisResponseDto;

import java.util.List;

public interface DevisService {
    DevisResponseDto soumettreDemande(DevisRequestDto devisRequestDto);


    List<DevisResponseDto> getMesDevis(Long clientId);



    List<DevisResponseDto> getDevisParStatut(Devis.StatutDevis statut);


    DevisResponseDto changerStatut(Long devisId, Devis.StatutDevis nouveauStatut);


    DevisResponseDto proposerMontant(Long devisId, Double montant);


    List<DevisResponseDto> rechercherParTitre(String keyword);


    List<DevisResponseDto> rechercherParLocalisation(String localisation);



    long compterDossiersEnAttente();


    Double getChiffreAffairesPrevisionnel();
}
