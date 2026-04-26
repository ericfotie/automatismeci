package dev.projectservice.Service;

import dev.projectservice.Model.Projet;
import dev.projectservice.dto.ProjetRequestDto;
import dev.projectservice.dto.ProjetResponseDto;

import java.util.List;

public interface ProjetService {

    ProjetResponseDto createProjet(ProjetRequestDto projetRequestDto);

    ProjetResponseDto updateProjet(Long id, ProjetRequestDto projetRequestDto);

    void deleteProjet(Long id);

    List<ProjetResponseDto> getAllProjets();


    ProjetResponseDto getProjetById(Long id);


    List<ProjetResponseDto> getProjetsByType(Projet.TypeProjet type);


    List<ProjetResponseDto> getProjetsByStatut(Projet.StatutProjet statut);


    List<ProjetResponseDto> searchByLocalisation(String city);


    List<ProjetResponseDto> getTopMajorProjects();


    Double getTotalBudgetByStatut(Projet.StatutProjet statut);
}
