package dev.projectservice.Repository;

import dev.projectservice.Model.Projet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProjetRepository extends JpaRepository<Projet,Long> {
    List<Projet> findByTypeProjet(Projet.TypeProjet typeProjet);

    List<Projet> findByStatut(Projet.StatutProjet statut);


    List<Projet> findByLocalisationContainingIgnoreCase(String localisation);


    List<Projet> findTop3ByOrderByBudgetEstimeDesc();


    List<Projet> findByTypeProjetAndStatut(Projet.TypeProjet typeProjet, Projet.StatutProjet statut);

    @Query("SELECT SUM(p.budgetEstime) FROM Projet p WHERE p.statut = :statut")
    Double sumBudgetByStatut(@Param("statut") Projet.StatutProjet statut);
}
