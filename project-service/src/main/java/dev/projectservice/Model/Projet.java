package dev.projectservice.Model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "projets")
public class Projet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titre;

    @Column(columnDefinition = "TEXT")
    private String description;
    // --- Champs de liaison Microservices ---
    @Column(name = "devis_id", nullable = false)
    private Long devisId; // Pour faire le lien avec order-service

    @Column(name = "client_email")
    private String clientEmail; //

    @Column(nullable = false)
    private String localisation;

    @Enumerated(EnumType.STRING)
    private TypeProjet typeProjet;

    @Enumerated(EnumType.STRING)
    private StatutProjet statut;

    private Double budgetEstime;

    private LocalDate dateDebut;

    private LocalDate dateFin;

    // Photo principale de mise en avant du projet
    @Column(name = "image_principale_url")
    private String imagePrincipaleUrl;


    @Column(name = "photo_couverture")
    private String photoCouverture;

    @ElementCollection
    @CollectionTable(name = "projet_images", joinColumns = @JoinColumn(name = "projet_id"))
    @Column(name = "image_url")
    private List<String> galerieImagesUrls;

    // Enums internes
    public enum TypeProjet {
        BATIMENT_R_PLUS_N, ROUTE, PONT, FORAGE, RENOVATION
    }

    public enum StatutProjet {
        ETUDE, EN_COURS, TERMINE, SUSPENDU
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocalisation() {
        return localisation;
    }

    public void setLocalisation(String localisation) {
        this.localisation = localisation;
    }

    public TypeProjet getTypeProjet() {
        return typeProjet;
    }

    public void setTypeProjet(TypeProjet typeProjet) {
        this.typeProjet = typeProjet;
    }

    public StatutProjet getStatut() {
        return statut;
    }

    public void setStatut(StatutProjet statut) {
        this.statut = statut;
    }

    public Double getBudgetEstime() {
        return budgetEstime;
    }

    public void setBudgetEstime(Double budgetEstime) {
        this.budgetEstime = budgetEstime;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public String getImagePrincipaleUrl() {
        return imagePrincipaleUrl;
    }

    public void setImagePrincipaleUrl(String imagePrincipaleUrl) {
        this.imagePrincipaleUrl = imagePrincipaleUrl;
    }

    public String getPhotoCouverture() {
        return photoCouverture;
    }

    public void setPhotoCouverture(String photoCouverture) {
        this.photoCouverture = photoCouverture;
    }

    public List<String> getGalerieImagesUrls() {
        return galerieImagesUrls;
    }

    public void setGalerieImagesUrls(List<String> galerieImagesUrls) {
        this.galerieImagesUrls = galerieImagesUrls;
    }

    public Long getDevisId() {
        return devisId;
    }

    public void setDevisId(Long devisId) {
        this.devisId = devisId;
    }

    public String getClientEmail() {
        return clientEmail;
    }

    public void setClientEmail(String clientEmail) {
        this.clientEmail = clientEmail;
    }
}