package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {

    Vehicule ajouterVehicule(Vehicule vehicule);
    Vehicule modifierVehicule(Vehicule vehicule);
    List<Vehicule> afficherToutesVehicule();
    Vehicule afficherVehiculeById(Long idVehicule);
    void supprimerVehicule(Long idVehicule);

    // Scénario 3
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    // ===== Atelier Keywords =====
    List<Vehicule> parMarque(String marque);                                   // 1
    List<Vehicule> parCategorie(CategorieVehicule categorie);                  // 2
    List<Vehicule> disponibles();                                              // 3
    List<Vehicule> marqueContient(String chaine);                              // 5
    List<Vehicule> modeleCommencePar(String chaine);                           // 6
    List<Vehicule> tarifSuperieurA(BigDecimal tarif);                          // 8
    List<Vehicule> tarifInferieurA(BigDecimal tarif);                          // 9
    List<Vehicule> tarifSuperieurOuEgalA(BigDecimal tarif);                    // 10
    List<Vehicule> marqueEtDisponible(String marque);                          // 11
    List<Vehicule> suvOuBerline();                                             // 12
    List<Vehicule> marqueEtTarifInferieur(String marque, BigDecimal tarif);    // 13
    List<Vehicule> disponiblesTarifCroissant();                                // 17
    List<Vehicule> tousTarifDecroissant();                                     // 18
}