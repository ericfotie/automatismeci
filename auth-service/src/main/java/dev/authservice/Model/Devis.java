package dev.authservice.Model;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "devis")
public class Devis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Référence à l'utilisateur qui fait la demande (User ID provenant de votre UserService)
    @Column(nullable = false)
    private Long clientId;

    @Column(nullable = false)
    private String titreBesoin; // Ex: Construction Villa R+1

    @Column(columnDefinition = "TEXT", nullable = false)
    private String descriptionDetaillee;

    @Column(nullable = false)
    private String localisationChantier;

    @Enumerated(EnumType.STRING)
    private TypeTravaux typeTravaux;

    @Enumerated(EnumType.STRING)
    private StatutDevis statut;

    private Double budgetEstimatifClient; // Ce que le client pense dépenser

    private Double montantProposeIngenieur; // Le prix réel après étude

    private LocalDateTime dateDemande;

    private LocalDateTime dateDerniereModification;

    // URL vers un document PDF ou un plan envoyé par le client (via Cloudinary/S3)
    private String documentPlanUrl;

    @PrePersist
    protected void onCreate() {
        this.dateDemande = LocalDateTime.now();
        this.statut = StatutDevis.EN_ATTENTE;
    }

    @PreUpdate
    protected void onUpdate() {
        this.dateDerniereModification = LocalDateTime.now();
    }

    public enum TypeTravaux {
        CONSTRUCTION_NEUVE,
        RENOVATION,
        EXPERTISE_TECHNIQUE,
        FORAGE_HYDRAULIQUE,
        PLANS_ET_DEVIS
    }

    public enum StatutDevis {
        EN_ATTENTE,
        EN_ETUDE,
        DEVIS_ENVOYE,
        VALIDE,
        REJETE,
        TRANSFORME_EN_PROJET      // Demande annulée
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public String getDescriptionDetaillee() {
        return descriptionDetaillee;
    }

    public void setDescriptionDetaillee(String descriptionDetaillee) {
        this.descriptionDetaillee = descriptionDetaillee;
    }

    public String getTitreBesoin() {
        return titreBesoin;
    }

    public void setTitreBesoin(String titreBesoin) {
        this.titreBesoin = titreBesoin;
    }

    public String getLocalisationChantier() {
        return localisationChantier;
    }

    public void setLocalisationChantier(String localisationChantier) {
        this.localisationChantier = localisationChantier;
    }

    public TypeTravaux getTypeTravaux() {
        return typeTravaux;
    }

    public void setTypeTravaux(TypeTravaux typeTravaux) {
        this.typeTravaux = typeTravaux;
    }

    public StatutDevis getStatut() {
        return statut;
    }

    public void setStatut(StatutDevis statut) {
        this.statut = statut;
    }

    public Double getBudgetEstimatifClient() {
        return budgetEstimatifClient;
    }

    public void setBudgetEstimatifClient(Double budgetEstimatifClient) {
        this.budgetEstimatifClient = budgetEstimatifClient;
    }

    public Double getMontantProposeIngenieur() {
        return montantProposeIngenieur;
    }

    public void setMontantProposeIngenieur(Double montantProposeIngenieur) {
        this.montantProposeIngenieur = montantProposeIngenieur;
    }

    public LocalDateTime getDateDemande() {
        return dateDemande;
    }

    public void setDateDemande(LocalDateTime dateDemande) {
        this.dateDemande = dateDemande;
    }

    public LocalDateTime getDateDerniereModification() {
        return dateDerniereModification;
    }

    public void setDateDerniereModification(LocalDateTime dateDerniereModification) {
        this.dateDerniereModification = dateDerniereModification;
    }

    public String getDocumentPlanUrl() {
        return documentPlanUrl;
    }

    public void setDocumentPlanUrl(String documentPlanUrl) {
        this.documentPlanUrl = documentPlanUrl;
    }
}