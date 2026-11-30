package tn.esprit.autoloc.controller;

import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IAgenceService;

import java.util.List;

@RestController
@RequestMapping("/agences")
public class AgenceController {

    private final IAgenceService agenceService;

    public AgenceController(IAgenceService agenceService) {
        this.agenceService = agenceService;
    }

    @GetMapping("/afficherToutesAgences")
    public List<Agence> getAllAgence() {
        return agenceService.afficherToutesAgences();
    }

    @GetMapping("/afficherAgenceById/{id}")
    public Agence getAgenceById(@PathVariable Long id) {
        return agenceService.afficherAgenceById(id);
    }

    @PostMapping("/ajouterAgence")
    public Agence ajouterAgence(@RequestBody Agence agence) {
        return agenceService.ajouterAgence(agence);
    }

    @PutMapping("/modifierAgence")
    public Agence modifierAgence(@RequestBody Agence agence) {
        return agenceService.modifierAgence(agence);
    }

    @DeleteMapping("/supprimerAgence/{idAgence}")
    public void supprimerAgence(@PathVariable Long idAgence) {
        agenceService.supprimerAgence(idAgence);
    }

    // Scénario 2 : nouvelle agence + deux véhicules
    @PostMapping("/ajouterAgenceEtAffecterVehicules")
    public Agence ajouterAgenceEtAffecterVehicules(@RequestBody AgenceVehiculesRequest request) {
        return agenceService.ajouterAgenceEtAffecterVehicules(request.agence(), request.vehicules());
    }

    // 4 : agences situées dans une ville donnée
    @GetMapping("/parVille")
    public List<Agence> parVille(@RequestParam("ville") String ville) {
        return agenceService.parVille(ville);
    }

    // 7 : agences dont le nom se termine par une chaîne
    @GetMapping("/nomFinitPar")
    public List<Agence> nomFinitPar(@RequestParam("chaine") String chaine) {
        return agenceService.nomFinitPar(chaine);
    }

    public record AgenceVehiculesRequest(Agence agence, List<Vehicule> vehicules) { }
}