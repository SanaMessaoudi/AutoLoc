package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // Partie I : recherches simples
    List<Vehicule> findByMarque(String marque);                          // 1
    List<Vehicule> findByCategorie(CategorieVehicule categorie);         // 2
    List<Vehicule> findByStatut(StatutVehicule statut);                  // 3 (appel avec DISPONIBLE)

    // Partie II : recherches partielles
    List<Vehicule> findByMarqueContaining(String chaine);                // 5
    List<Vehicule> findByModeleStartingWith(String chaine);              // 6

    // Partie III : comparaisons numériques
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);        // 8  (100)
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);           // 9  (50)
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);   // 10 (80)

    // Partie IV : critères combinés
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);                     // 11
    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule c1, CategorieVehicule c2);          // 12 (SUV, BERLINE)
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif);         // 13

    // Partie VI : tri
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);   // 17
    List<Vehicule> findAllByOrderByTarifJournalierDesc();                          // 18
}