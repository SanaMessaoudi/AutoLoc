package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
@RequiredArgsConstructor
public class IAgenceServiceImp implements IAgenceService {

    private final AgenceRepository agenceRepository;
    private final VehiculeRepository vehiculeRepository;

    @Override
    public Agence ajouterAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence modifierAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public List<Agence> afficherToutesAgences() {
        return agenceRepository.findAll();
    }

    @Override
    public Agence afficherAgenceById(Long idAgence) {
        return agenceRepository.findById(idAgence).orElse(null);
    }

    @Override
    public void supprimerAgence(Long idAgence) {
        agenceRepository.deleteById(idAgence);
    }

    // Scénario 2 : nouvelle agence + deux véhicules
    @Override
    @Transactional
    public Agence ajouterAgenceEtAffecterVehicules(Agence agence, List<Vehicule> vehicules) {

        // 1. Enregistrer l'agence
        Agence agenceSauvegardee = agenceRepository.save(agence);

        // 2. Affecter chaque véhicule à l'agence puis l'enregistrer
        for (Vehicule v : vehicules) {
            v.setAgence(agenceSauvegardee);
            vehiculeRepository.save(v);
        }

        return agenceSauvegardee;
    }

    @Override
    public List<Agence> parVille(String ville) {            // 4
        return agenceRepository.findByVille(ville);
    }

    @Override
    public List<Agence> nomFinitPar(String chaine) {        // 7
        return agenceRepository.findByNomEndingWith(chaine);
    }

    // Question 2 : s'exécute 2 minutes après la fin de chaque exécution
    @Scheduled(fixedDelay = 2, timeUnit = TimeUnit.MINUTES)
    public void suivreNombreAgences() {
        List<Agence> agences = agenceRepository.findAll();
        log.info("Nombre total d'agences : {}", agences.size());
        log.info("Date et heure de la vérification : {}", LocalDateTime.now());
    }
}