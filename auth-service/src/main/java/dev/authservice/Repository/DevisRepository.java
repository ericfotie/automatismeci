package dev.authservice.Repository;

import dev.authservice.Model.Devis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface DevisRepository extends JpaRepository<Devis,Long> {
    List<Devis> findByClientId(Long clientId);


    List<Devis> findByStatut(Devis.StatutDevis statut);


    List<Devis> findByTypeTravaux(Devis.TypeTravaux typeTravaux);


    List<Devis> findByTitreBesoinContainingIgnoreCase(String keyword);


    long countByStatut(Devis.StatutDevis statut);


    @Query("SELECT SUM(d.montantProposeIngenieur) FROM Devis d WHERE d.statut = 'VALIDE'")
    Double sumTotalValueValidatedDevis();


    List<Devis> findByLocalisationChantierContainingIgnoreCase(String localisation);

}
