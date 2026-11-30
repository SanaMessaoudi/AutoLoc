package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;

public interface IAgenceService {
    Agence ajouterAgence(Agence agence);
    Agence modifierAgence(Agence agence);
    List<Agence> afficherToutesAgences();
    Agence afficherAgenceById(Long id);
    void supprimerAgence(Long id);

    Agence ajouterAgenceEtAffecterVehicules(Agence agence, List<Vehicule> vehicules);  // Scénario 2

    List<Agence> parVille(String ville);          // 4
    List<Agence> nomFinitPar(String chaine);      // 7
}