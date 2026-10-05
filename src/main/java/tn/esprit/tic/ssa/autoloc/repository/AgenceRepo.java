package tn.esprit.tic.ssa.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.tic.ssa.autoloc.domain.Agence;

public interface AgenceRepo extends JpaRepository<Agence, Long> {
}
