package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/vehicule")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @PostMapping("/ajouterVehicule")
    public Vehicule ajouterVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouterVehicule(vehicule);
    }

    @PutMapping("/modifierVehicule")
    public Vehicule modifierVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifierVehicule(vehicule);
    }

    @DeleteMapping("/supprimerVehicule/{idVehicule}")
    public void supprimerVehicule(@PathVariable Long idVehicule) {
        vehiculeService.supprimerVehicule(idVehicule);
    }

    @GetMapping("/afficherToutesVehicules")
    public List<Vehicule> getAllVehicules() {
        return vehiculeService.afficherToutesVehicule();
    }

    @GetMapping("/afficherVehiculeById/{id}")
    public Vehicule getVehiculeById(@PathVariable Long id) {
        return vehiculeService.afficherVehiculeById(id);
    }

    // Scénario 3 : affecter un équipement à un véhicule (au départ)
    @Operation(summary = "affecter un équipement à un véhicule")
    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    // Scénario 3 : désaffecter un équipement d'un véhicule (au retour)
    @Operation(summary = "désaffecter un équipement d'un véhicule")
    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    // ===== Atelier Keywords =====

    @GetMapping("/parMarque")                                   // 1
    public List<Vehicule> parMarque(@RequestParam("marque") String marque) {
        return vehiculeService.parMarque(marque);
    }

    @GetMapping("/parCategorie")                                // 2
    public List<Vehicule> parCategorie(@RequestParam("categorie") CategorieVehicule categorie) {
        return vehiculeService.parCategorie(categorie);
    }

    @GetMapping("/disponibles")                                 // 3
    public List<Vehicule> disponibles() {
        return vehiculeService.disponibles();
    }

    @GetMapping("/marqueContient")                              // 5
    public List<Vehicule> marqueContient(@RequestParam("chaine") String chaine) {
        return vehiculeService.marqueContient(chaine);
    }

    @GetMapping("/modeleCommencePar")                           // 6
    public List<Vehicule> modeleCommencePar(@RequestParam("chaine") String chaine) {
        return vehiculeService.modeleCommencePar(chaine);
    }

    @GetMapping("/tarifSuperieurA")                             // 8
    public List<Vehicule> tarifSuperieurA(@RequestParam("tarif") BigDecimal tarif) {
        return vehiculeService.tarifSuperieurA(tarif);
    }

    @GetMapping("/tarifInferieurA")                             // 9
    public List<Vehicule> tarifInferieurA(@RequestParam("tarif") BigDecimal tarif) {
        return vehiculeService.tarifInferieurA(tarif);
    }

    @GetMapping("/tarifSuperieurOuEgalA")                       // 10
    public List<Vehicule> tarifSuperieurOuEgalA(@RequestParam("tarif") BigDecimal tarif) {
        return vehiculeService.tarifSuperieurOuEgalA(tarif);
    }

    @GetMapping("/marqueEtDisponible")                          // 11
    public List<Vehicule> marqueEtDisponible(@RequestParam("marque") String marque) {
        return vehiculeService.marqueEtDisponible(marque);
    }

    @GetMapping("/suvOuBerline")                                // 12
    public List<Vehicule> suvOuBerline() {
        return vehiculeService.suvOuBerline();
    }

    @GetMapping("/marqueEtTarifInferieur")                      // 13
    public List<Vehicule> marqueEtTarifInferieur(@RequestParam("marque") String marque,
                                                 @RequestParam("tarif") BigDecimal tarif) {
        return vehiculeService.marqueEtTarifInferieur(marque, tarif);
    }

    @GetMapping("/disponiblesTarifCroissant")                   // 17
    public List<Vehicule> disponiblesTarifCroissant() {
        return vehiculeService.disponiblesTarifCroissant();
    }

    @GetMapping("/tousTarifDecroissant")                        // 18
    public List<Vehicule> tousTarifDecroissant() {
        return vehiculeService.tousTarifDecroissant();
    }
}