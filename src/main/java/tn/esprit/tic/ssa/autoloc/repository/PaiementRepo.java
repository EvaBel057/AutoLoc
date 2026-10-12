package tn.esprit.tic.ssa.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import tn.esprit.tic.ssa.autoloc.domain.Paiement;
public interface PaiementRepo extends JpaRepository<Paiement, Long> {
}
