package dev.projectservice.Controller;

import dev.projectservice.Model.Projet;
import dev.projectservice.Service.ProjetService;
import dev.projectservice.dto.ProjetRequestDto;
import dev.projectservice.dto.ProjetResponseDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/projets")
public class ProjetController {

    private final ProjetService projetService;

    public ProjetController(ProjetService projetService) {
        this.projetService = projetService;
    }

    // --- CRÉATION ET MODIFICATION (ADMIN) ---

    @PostMapping
    public ResponseEntity<ProjetResponseDto> createProjet(@Valid @RequestBody ProjetRequestDto dto) {
        return new ResponseEntity<>(projetService.createProjet(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjetResponseDto> updateProjet(
            @PathVariable Long id,
            @Valid @RequestBody ProjetRequestDto dto) {
        return ResponseEntity.ok(projetService.updateProjet(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProjet(@PathVariable Long id) {
        projetService.deleteProjet(id);
        return ResponseEntity.noContent().build();
    }

    // --- LECTURE ET FILTRES (PUBLIC / MOBILE) ---

    @GetMapping
    public ResponseEntity<List<ProjetResponseDto>> getAllProjets() {
        return ResponseEntity.ok(projetService.getAllProjets());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjetResponseDto> getProjetById(@PathVariable Long id) {
        return ResponseEntity.ok(projetService.getProjetById(id));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<ProjetResponseDto>> getProjetsByType(@PathVariable Projet.TypeProjet type) {
        return ResponseEntity.ok(projetService.getProjetsByType(type));
    }

    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<ProjetResponseDto>> getProjetsByStatut(@PathVariable Projet.StatutProjet statut) {
        return ResponseEntity.ok(projetService.getProjetsByStatut(statut));
    }

    // --- RECHERCHE ET DASHBOARD ---

    @GetMapping("/search")
    public ResponseEntity<List<ProjetResponseDto>> searchByLocalisation(@RequestParam String city) {
        return ResponseEntity.ok(projetService.searchByLocalisation(city));
    }

    @GetMapping("/top-major")
    public ResponseEntity<List<ProjetResponseDto>> getTopProjects() {
        return ResponseEntity.ok(projetService.getTopMajorProjects());
    }

    @GetMapping("/stats/budget/{statut}")
    public ResponseEntity<Double> getTotalBudgetByStatut(@PathVariable Projet.StatutProjet statut) {
        return ResponseEntity.ok(projetService.getTotalBudgetByStatut(statut));
    }
}