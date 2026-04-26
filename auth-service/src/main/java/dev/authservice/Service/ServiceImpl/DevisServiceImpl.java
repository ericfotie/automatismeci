package dev.authservice.Service.ServiceImpl;

import dev.authservice.Mapper.DevisMapper;
import dev.authservice.Model.Devis;
import dev.authservice.Repository.DevisRepository;
import dev.authservice.Service.DevisService;
import dev.authservice.dto.DevisRequestDto;
import dev.authservice.dto.DevisResponseDto;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@Transactional
public class DevisServiceImpl implements DevisService {

    private final DevisRepository devisRepository;
    private final DevisMapper devisMapper;

    public DevisServiceImpl(DevisRepository devisRepository, DevisMapper devisMapper) {
        this.devisRepository = devisRepository;
        this.devisMapper = devisMapper;
    }

    @Override
    public DevisResponseDto soumettreDemande(DevisRequestDto dto) {
        log.info("Soumission d'une nouvelle demande de devis pour le client ID: {}", dto.clientId());
        Devis devis = devisMapper.toEntity(dto);
        // Le statut initial est géré par @PrePersist dans l'entité
        Devis savedDevis = devisRepository.save(devis);
        return devisMapper.toResponseDto(savedDevis);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DevisResponseDto> getMesDevis(Long clientId) {
        return devisRepository.findByClientId(clientId).stream()
                .map(devisMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<DevisResponseDto> getDevisParStatut(Devis.StatutDevis statut) {
        return devisRepository.findByStatut(statut).stream()
                .map(devisMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public DevisResponseDto changerStatut(Long devisId, Devis.StatutDevis nouveauStatut) {
        log.info("Changement de statut pour le devis {}: {}", devisId, nouveauStatut);
        Devis devis = devisRepository.findById(devisId)
                .orElseThrow(() -> new EntityNotFoundException("Devis non trouvé avec l'ID: " + devisId));

        devis.setStatut(nouveauStatut);
        return devisMapper.toResponseDto(devisRepository.save(devis));
    }

    @Override
    public DevisResponseDto proposerMontant(Long devisId, Double montant) {
        log.info("Proposition d'un montant de {} pour le devis {}", montant, devisId);
        Devis devis = devisRepository.findById(devisId)
                .orElseThrow(() -> new EntityNotFoundException("Devis non trouvé avec l'ID: " + devisId));

        devis.setMontantProposeIngenieur(montant);
        // On peut imaginer qu'une fois le montant proposé, le statut change automatiquement
        devis.setStatut(Devis.StatutDevis.DEVIS_ENVOYE);

        return devisMapper.toResponseDto(devisRepository.save(devis));
    }

    @Override
    @Transactional(readOnly = true)
    public List<DevisResponseDto> rechercherParTitre(String keyword) {
        return devisRepository.findByTitreBesoinContainingIgnoreCase(keyword).stream()
                .map(devisMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<DevisResponseDto> rechercherParLocalisation(String localisation) {
        return devisRepository.findByLocalisationChantierContainingIgnoreCase(localisation).stream()
                .map(devisMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public long compterDossiersEnAttente() {
        return devisRepository.countByStatut(Devis.StatutDevis.EN_ATTENTE);
    }

    @Override
    @Transactional(readOnly = true)
    public Double getChiffreAffairesPrevisionnel() {
        Double total = devisRepository.sumTotalValueValidatedDevis();
        return total != null ? total : 0.0;
    }
}