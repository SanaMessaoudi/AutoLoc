package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.EquipementRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
@AllArgsConstructor
@Slf4j
public class IVehiculeServiceImp implements IVehiculeService {

    private final VehiculeRepository vehiculeRepository;
    private final EquipementRepository equipementRepository;

    @Override
    public Vehicule ajouterVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule modifierVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public List<Vehicule> afficherToutesVehicule() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule afficherVehiculeById(Long idVehicule) {
        return vehiculeRepository.findById(idVehicule).orElse(null);
    }

    @Override
    public void supprimerVehicule(Long idVehicule) {
        vehiculeRepository.deleteById(idVehicule);
    }

    // Scénario 3 : affecter un équipement à un véhicule (au départ)
    @Override
    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).get();
        Equipement equipement = equipementRepository.findById(idEquipement).get();
        vehicule.getEquipements().add(equipement);
        return vehiculeRepository.save(vehicule);
    }

    // Scénario 3 : désaffecter un équipement d'un véhicule (au retour)
    @Override
    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).get();
        Equipement equipement = equipementRepository.findById(idEquipement).get();
        vehicule.getEquipements().remove(equipement);
        return vehiculeRepository.save(vehicule);
    }

    // ===== Atelier Keywords =====

    @Override
    public List<Vehicule> parMarque(String marque) {                              // 1
        return vehiculeRepository.findByMarque(marque);
    }

    @Override
    public List<Vehicule> parCategorie(CategorieVehicule categorie) {             // 2
        return vehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> disponibles() {                                         // 3
        return vehiculeRepository.findByStatut(StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> marqueContient(String chaine) {                         // 5
        return vehiculeRepository.findByMarqueContaining(chaine);
    }

    @Override
    public List<Vehicule> modeleCommencePar(String chaine) {                      // 6
        return vehiculeRepository.findByModeleStartingWith(chaine);
    }

    @Override
    public List<Vehicule> tarifSuperieurA(BigDecimal tarif) {                     // 8
        return vehiculeRepository.findByTarifJournalierGreaterThan(tarif);
    }

    @Override
    public List<Vehicule> tarifInferieurA(BigDecimal tarif) {                     // 9
        return vehiculeRepository.findByTarifJournalierLessThan(tarif);
    }

    @Override
    public List<Vehicule> tarifSuperieurOuEgalA(BigDecimal tarif) {               // 10
        return vehiculeRepository.findByTarifJournalierGreaterThanEqual(tarif);
    }

    @Override
    public List<Vehicule> marqueEtDisponible(String marque) {                     // 11
        return vehiculeRepository.findByMarqueAndStatut(marque, StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> suvOuBerline() {                                        // 12
        return vehiculeRepository.findByCategorieOrCategorie(
                CategorieVehicule.SUV, CategorieVehicule.BERLINE);
    }

    @Override
    public List<Vehicule> marqueEtTarifInferieur(String marque, BigDecimal tarif) { // 13
        return vehiculeRepository.findByMarqueAndTarifJournalierLessThan(marque, tarif);
    }

    @Override
    public List<Vehicule> disponiblesTarifCroissant() {                           // 17
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> tousTarifDecroissant() {                                // 18
        return vehiculeRepository.findAllByOrderByTarifJournalierDesc();
    }

    // ===== Tâches planifiées =====

    // Question 1 : démarre après 5 s, puis se répète toutes les 60 s
    @Scheduled(initialDelay = 5, fixedRate = 60, timeUnit = TimeUnit.SECONDS)
    public void actualiserEtatVehicules() {
        List<Vehicule> vehicules = vehiculeRepository.findAll();
        log.info("Nombre total de véhicules : {}", vehicules.size());
        log.info("Date et heure de l'actualisation : {}", LocalDateTime.now());
    }

    // Question 3 : rapport des véhicules
    @Scheduled(cron = "0/10 * * * * ?")
    public void genererRapportVehicules() {
        List<Vehicule> vehicules = vehiculeRepository.findAll();
        int total = vehicules.size();
        log.info("===== RAPPORT DES VÉHICULES =====");
        log.info("Nombre total de véhicules : {}", total);
        log.info("Rapport généré le : {}", LocalDateTime.now());
    }
}