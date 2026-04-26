package dev.notificationservice.Controller;

import dev.notificationservice.Service.NotificationService;
import dev.notificationservice.dto.NotificationRequestDto;
import dev.notificationservice.dto.NotificationResponseDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    // --- Endpoints pour l'Utilisateur (Mobile/Web) ---

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<NotificationResponseDto>> getMesNotifications(@PathVariable Long userId) {
        return ResponseEntity.ok(notificationService.getNotificationsParUtilisateur(userId));
    }

    @GetMapping("/user/{userId}/unread")
    public ResponseEntity<List<NotificationResponseDto>> getMesNotificationsNonLues(@PathVariable Long userId) {
        return ResponseEntity.ok(notificationService.getNotificationsNonLues(userId));
    }

    @PatchMapping("/{id}/read")
    public ResponseEntity<Void> marquerCommeLu(@PathVariable Long id) {
        notificationService.marquerCommeLu(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/user/{userId}/read-all")
    public ResponseEntity<Void> toutMarquerCommeLu(@PathVariable Long userId) {
        notificationService.toutMarquerCommeLu(userId);
        return ResponseEntity.noContent().build();
    }

    // --- Endpoints Système / Admin ---

    @PostMapping("/send")
    public ResponseEntity<NotificationResponseDto> envoyerNotification(@Valid @RequestBody NotificationRequestDto dto) {
        return new ResponseEntity<>(notificationService.envoyerNotification(dto), HttpStatus.CREATED);
    }

    @DeleteMapping("/purge")
    public ResponseEntity<String> purgerNotifications(@RequestParam(defaultValue = "30") int jours) {
        notificationService.purgerAnciennesNotifications(jours);
        return ResponseEntity.ok("Purge des notifications de plus de " + jours + " jours effectuée.");
    }
}