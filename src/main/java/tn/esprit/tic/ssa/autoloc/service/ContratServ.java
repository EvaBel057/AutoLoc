package tn.esprit.tic.ssa.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tic.ssa.autoloc.domain.Contrat;
import tn.esprit.tic.ssa.autoloc.repository.ContratRepo;

import java.util.List;
@AllArgsConstructor
@Service
public class ContratServ implements IContratServ {
    ContratRepo contratRepo;
    @Override
    public List<Contrat> retrieveAllContrats() {
        return contratRepo.findAll();
    }

    @Override
    public Contrat addContrat(Contrat c) {
        return contratRepo.save(c);
    }

    @Override
    public Contrat updateContrat(Contrat c) {
        return contratRepo.save(c);
    }
    @Override
    public Contrat retrieveContrat(Long idContrat) {
        return contratRepo.findById(idContrat).orElse(null);
    }

    @Override
    public void removeContrat(Long idContrat) {
        contratRepo.deleteById(idContrat);
    }

    @Override
    public List<Contrat> addContrats(List<Contrat> contrats) {
        return contratRepo.saveAll(contrats);
    }
}
