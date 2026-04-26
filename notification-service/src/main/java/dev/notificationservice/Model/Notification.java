package dev.notificationservice.Model;

import jakarta.persistence.*; // Utilise jakarta pour @Id, @Entity, @Table, etc.
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
// Correction de la faute de frappe "ntification" -> "notification"
@Table(name = "notification")
@Builder
public class Notification {

    @Id // Importé depuis jakarta.persistence.Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId; // Destinataire
    private String titre;
    private String message;

    @Enumerated(EnumType.STRING)
    private TypeNotification type; // DEVIS_RECU, STATUS_UPDATE, etc.

    private LocalDateTime dateEnvoi;
    private boolean lu;

    @PrePersist
    protected void onCreate() {
        this.dateEnvoi = LocalDateTime.now();
        this.lu = false;
    }

    public enum TypeNotification {
        DEVIS_RECU, STATUS_UPDATE, RAPPEL_PAIEMENT, BIENVENUE
    }

    // --- Getters et Setters ---
    // Note : Avec @Builder, @Data (de Lombok) serait plus court que d'écrire tous les getters/setters manuellement.

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public TypeNotification getType() {
        return type;
    }

    public void setType(TypeNotification type) {
        this.type = type;
    }

    public LocalDateTime getDateEnvoi() {
        return dateEnvoi;
    }

    public void setDateEnvoi(LocalDateTime dateEnvoi) {
        this.dateEnvoi = dateEnvoi;
    }

    public boolean isLu() {
        return lu;
    }

    public void setLu(boolean lu) {
        this.lu = lu;
    }
}