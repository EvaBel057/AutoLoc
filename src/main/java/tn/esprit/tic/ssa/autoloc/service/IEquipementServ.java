package tn.esprit.tic.ssa.autoloc.service;

import tn.esprit.tic.ssa.autoloc.domain.Equipement;

import java.util.List;

public interface IEquipementServ {
    List<Equipement> retrieveAllEquipements();
    Equipement addEquipement(Equipement c);
    Equipement updateEquipement(Equipement c);
    Equipement retrieveEquipement(Long idEquipement);
    void removeEquipement(Long idEquipement);
    List<Equipement> addEquipements (List<Equipement> equipements);
}
