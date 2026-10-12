package tn.esprit.tic.ssa.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tic.ssa.autoloc.domain.Agence;
import tn.esprit.tic.ssa.autoloc.repository.AgenceRepo;

import java.util.List;
@AllArgsConstructor
@Service
public class AgenceServ implements  IAgenceServ {

    AgenceRepo agenceRepo;
    @Override
    public List<Agence> retrieveAllAgences() {
        return agenceRepo.findAll();
    }

    @Override
    public Agence addAgence(Agence c) {
        return agenceRepo.save(c);
    }

    @Override
    public Agence updateAgence(Agence c) {
        return agenceRepo.save(c);
    }
    @Override
    public Agence retrieveAgence(Long idAgence) {
        return agenceRepo.findById(idAgence).orElse(null);
    }

    @Override
    public void removeAgence(Long idAgence) {
        agenceRepo.deleteById(idAgence);
    }

    @Override
    public List<Agence> addAgences(List<Agence> agences) {
        return agenceRepo.saveAll(agences);
    }
}
