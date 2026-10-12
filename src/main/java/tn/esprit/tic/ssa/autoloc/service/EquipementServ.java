package tn.esprit.tic.ssa.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tic.ssa.autoloc.domain.Equipement;
import tn.esprit.tic.ssa.autoloc.repository.EquipementRepo;

import java.util.List;
@AllArgsConstructor
@Service
public class EquipementServ implements  IEquipementServ {
    EquipementRepo equipementRepo;
    @Override
    public List<Equipement> retrieveAllEquipements() {
        return equipementRepo.findAll();
    }

    @Override
    public Equipement addEquipement(Equipement c) {
        return equipementRepo.save(c);
    }

    @Override
    public Equipement updateEquipement(Equipement c) {
        return equipementRepo.save(c);
    }
    @Override
    public Equipement retrieveEquipement(Long idEquipement) {
        return equipementRepo.findById(idEquipement).orElse(null);
    }

    @Override
    public void removeEquipement(Long idEquipement) {
        equipementRepo.deleteById(idEquipement);
    }

    @Override
    public List<Equipement> addEquipements(List<Equipement> equipements) {
        return equipementRepo.saveAll(equipements);
    }
}
