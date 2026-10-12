package tn.esprit.tic.ssa.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tic.ssa.autoloc.domain.Paiement;
import tn.esprit.tic.ssa.autoloc.repository.PaiementRepo;

import java.util.List;
@AllArgsConstructor
@Service
public class PaiementServ implements  IPaiementServ {
    PaiementRepo paiementRepo;
    @Override
    public List<Paiement> retrieveAllPaiements() {
        return paiementRepo.findAll();
    }

    @Override
    public Paiement addPaiement(Paiement c) {
        return paiementRepo.save(c);
    }

    @Override
    public Paiement updatePaiement(Paiement c) {
        return paiementRepo.save(c);
    }
    @Override
    public Paiement retrievePaiement(Long idPaiement) {
        return paiementRepo.findById(idPaiement).orElse(null);
    }

    @Override
    public void removePaiement(Long idPaiement) {
        paiementRepo.deleteById(idPaiement);
    }

    @Override
    public List<Paiement> addPaiements(List<Paiement> paiements) {
        return paiementRepo.saveAll(paiements);
    }
}
