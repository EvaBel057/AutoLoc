package tn.esprit.tic.ssa.autoloc.service;

import tn.esprit.tic.ssa.autoloc.domain.Vehicule;

import java.util.List;

public interface IVehiculeServ {
    List<Vehicule> retrieveAllVehicules();
    Vehicule addVehicule(Vehicule c);
    Vehicule updateVehicule(Vehicule c);
    Vehicule retrieveVehicule(Long idVehicule);
    void removeVehicule(Long idVehicule);
    List<Vehicule> addVehicules (List<Vehicule> vehicules);
}
