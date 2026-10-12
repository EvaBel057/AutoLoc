package tn.esprit.tic.ssa.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tic.ssa.autoloc.domain.Vehicule;
import tn.esprit.tic.ssa.autoloc.repository.VehiculeRepo;

import java.util.List;
@AllArgsConstructor
@Service
public class VehiculeServ implements  IVehiculeServ{
    VehiculeRepo vehiculeRepo;
    @Override
    public List<Vehicule> retrieveAllVehicules() {
        return vehiculeRepo.findAll();
    }

    @Override
    public Vehicule addVehicule(Vehicule c) {
        return vehiculeRepo.save(c);
    }

    @Override
    public Vehicule updateVehicule(Vehicule c) {
        return vehiculeRepo.save(c);
    }
    @Override
    public Vehicule retrieveVehicule(Long idVehicule) {
        return vehiculeRepo.findById(idVehicule).orElse(null);
    }

    @Override
    public void removeVehicule(Long idVehicule) {
        vehiculeRepo.deleteById(idVehicule);
    }

    @Override
    public List<Vehicule> addVehicules(List<Vehicule> vehicules) {
        return vehiculeRepo.saveAll(vehicules);
    }
}
