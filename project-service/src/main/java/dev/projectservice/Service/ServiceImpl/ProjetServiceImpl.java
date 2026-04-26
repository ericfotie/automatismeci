package dev.projectservice.Service.ServiceImpl;

import dev.projectservice.Mapper.ProjetMapper;
import dev.projectservice.Model.Projet;
import dev.projectservice.Repository.ProjetRepository;
import dev.projectservice.Service.ProjetService;
import dev.projectservice.dto.ProjectEvent;
import dev.projectservice.dto.ProjetRequestDto;
import dev.projectservice.dto.ProjetResponseDto;
import dev.projectservice.producer.ProjectProducer;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@Transactional
public class ProjetServiceImpl implements ProjetService {

    private final ProjetRepository projetRepository;
    private final ProjetMapper projetMapper;
    private final ProjectProducer projectProducer;

    public ProjetServiceImpl(ProjetRepository projetRepository, ProjetMapper projetMapper, ProjectProducer projectProducer) {
        this.projetRepository = projetRepository;
        this.projetMapper = projetMapper;
        this.projectProducer = projectProducer;
    }

    @Override
    public ProjetResponseDto createProjet(ProjetRequestDto dto) {
        log.info("Création d'un nouveau projet : {}", dto.titre());
        Projet projet = projetMapper.toEntity(dto);
        Projet savedProjet = projetRepository.save(projet);

        // Notification Kafka : Création
        projectProducer.emitProjectEvent(new ProjectEvent(
                savedProjet.getId(),
                savedProjet.getDevisId(),
                savedProjet.getTitre(),
                savedProjet.getClientEmail(),
                "STARTED", // Statut initial
                LocalDateTime.now()
        ));

        return projetMapper.toResponseDto(savedProjet);
    }

    @Override
    public ProjetResponseDto updateProjet(Long id, ProjetRequestDto dto) {
        log.info("Mise à jour du projet ID : {}", id);
        Projet existingProjet = projetRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Projet non trouvé avec l'ID : " + id));

        projetMapper.updateProjetFromDto(existingProjet, dto);
        Projet updatedProjet = projetRepository.save(existingProjet);

        // Notification Kafka : Mise à jour (essentiel pour le suivi du chantier)
        projectProducer.emitProjectEvent(new ProjectEvent(
                updatedProjet.getId(),
                updatedProjet.getDevisId(),
                updatedProjet.getTitre(),
                updatedProjet.getClientEmail(),
                updatedProjet.getStatut().name(), // Dynamique : EN_COURS, TERMINE, etc.
                LocalDateTime.now()
        ));

        return projetMapper.toResponseDto(updatedProjet);
    }

    @Override
    public void deleteProjet(Long id) {
        log.warn("Suppression du projet ID : {}", id);
        Projet projet = projetRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Impossible de supprimer : Projet non trouvé ID : " + id));

        projetRepository.deleteById(id);

        // Notification Kafka : Suppression
        projectProducer.emitProjectEvent(new ProjectEvent(
                id,
                projet.getDevisId(),
                projet.getTitre(),
                projet.getClientEmail(),
                "DELETED",
                LocalDateTime.now()
        ));
    }

    // --- Les méthodes de lecture restent identiques (Read-Only) ---
    @Override @Transactional(readOnly = true)
    public List<ProjetResponseDto> getAllProjets() {
        return projetRepository.findAll().stream().map(projetMapper::toResponseDto).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public ProjetResponseDto getProjetById(Long id) {
        return projetRepository.findById(id).map(projetMapper::toResponseDto)
                .orElseThrow(() -> new EntityNotFoundException("Projet non trouvé ID : " + id));
    }

    @Override @Transactional(readOnly = true)
    public List<ProjetResponseDto> getProjetsByType(Projet.TypeProjet type) {
        return projetRepository.findByTypeProjet(type).stream().map(projetMapper::toResponseDto).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public List<ProjetResponseDto> getProjetsByStatut(Projet.StatutProjet statut) {
        return projetRepository.findByStatut(statut).stream().map(projetMapper::toResponseDto).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public List<ProjetResponseDto> searchByLocalisation(String city) {
        return projetRepository.findByLocalisationContainingIgnoreCase(city).stream().map(projetMapper::toResponseDto).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public List<ProjetResponseDto> getTopMajorProjects() {
        return projetRepository.findTop3ByOrderByBudgetEstimeDesc().stream().map(projetMapper::toResponseDto).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public Double getTotalBudgetByStatut(Projet.StatutProjet statut) {
        Double total = projetRepository.sumBudgetByStatut(statut);
        return total != null ? total : 0.0;
    }
}