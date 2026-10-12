package tn.esprit.tic.ssa.autoloc.service;

import tn.esprit.tic.ssa.autoloc.domain.Paiement;

import java.util.List;

public interface IPaiementServ {
    List<Paiement> retrieveAllPaiements();
    Paiement addPaiement(Paiement c);
    Paiement updatePaiement(Paiement c);
    Paiement retrievePaiement(Long idPaiement);
    void removePaiement(Long idPaiement);
    List<Paiement> addPaiements (List<Paiement> paiements);
}
