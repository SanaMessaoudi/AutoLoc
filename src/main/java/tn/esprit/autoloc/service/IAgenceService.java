package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;

public interface IAgenceService {
    Agence ajouterAgence(Agence agence);
    Agence modifierAgence(Agence agence);
    List<Agence> afficherToutesAgences();
    Agence afficherAgenceById(Long idAgence);
    void supprimerAgence(Long idAgence);
    Agence ajouterAgenceEtAffecterVehicules(Agence agence, List<Vehicule> vehicules);




}

