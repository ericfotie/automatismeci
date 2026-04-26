package dev.authservice.Controller;

import dev.authservice.Model.Devis;
import dev.authservice.Service.DevisService;
import dev.authservice.dto.DevisRequestDto;
import dev.authservice.dto.DevisResponseDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/devis")
public class DevisController {

    private final DevisService devisService;

    public DevisController(DevisService devisService) {
        this.devisService = devisService;
    }

    // --- ENDPOINTS CLIENT ---

    @PostMapping("/soumettre")
    public ResponseEntity<DevisResponseDto> soumettreDemande(@Valid @RequestBody DevisRequestDto dto) {
        return new ResponseEntity<>(devisService.soumettreDemande(dto), HttpStatus.CREATED);
    }

    @GetMapping("/mes-demandes/{clientId}")
    public ResponseEntity<List<DevisResponseDto>> getMesDevis(@PathVariable Long clientId) {
        return ResponseEntity.ok(devisService.getMesDevis(clientId));
    }

    // --- ENDPOINTS INGÉNIEUR (GESTION) ---

    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<DevisResponseDto>> getDevisParStatut(@PathVariable Devis.StatutDevis statut) {
        return ResponseEntity.ok(devisService.getDevisParStatut(statut));
    }

    @PatchMapping("/{id}/statut")
    public ResponseEntity<DevisResponseDto> changerStatut(
            @PathVariable Long id,
            @RequestParam Devis.StatutDevis nouveauStatut) {
        return ResponseEntity.ok(devisService.changerStatut(id, nouveauStatut));
    }

    @PatchMapping("/{id}/proposer-montant")
    public ResponseEntity<DevisResponseDto> proposerMontant(
            @PathVariable Long id,
            @RequestParam Double montant) {
        return ResponseEntity.ok(devisService.proposerMontant(id, montant));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DevisResponseDto> getDevisDetails(@PathVariable Long id) {
        // Note: Nous utilisons ici le service pour récupérer les détails
        return ResponseEntity.ok(devisService.rechercherParTitre("").stream()
                .filter(d -> d.id().equals(id))
                .findFirst()
                .orElseThrow());
    }

    // --- RECHERCHE ET ANALYSE ---

    @GetMapping("/recherche/titre")
    public ResponseEntity<List<DevisResponseDto>> rechercherParTitre(@RequestParam String keyword) {
        return ResponseEntity.ok(devisService.rechercherParTitre(keyword));
    }

    @GetMapping("/recherche/localisation")
    public ResponseEntity<List<DevisResponseDto>> rechercherParLocalisation(@RequestParam String ville) {
        return ResponseEntity.ok(devisService.rechercherParLocalisation(ville));
    }

    @GetMapping("/stats/en-attente/count")
    public ResponseEntity<Long> compterEnAttente() {
        return ResponseEntity.ok(devisService.compterDossiersEnAttente());
    }

    @GetMapping("/stats/ca-previsionnel")
    public ResponseEntity<Double> getCaPrevisionnel() {
        return ResponseEntity.ok(devisService.getChiffreAffairesPrevisionnel());
    }
}