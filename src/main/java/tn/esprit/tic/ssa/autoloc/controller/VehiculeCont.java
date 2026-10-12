package tn.esprit.tic.ssa.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.ssa.autoloc.domain.Vehicule;
import tn.esprit.tic.ssa.autoloc.service.IVehiculeServ;

import java.util.List;

@RestController
@RequestMapping("/vehicule")
@AllArgsConstructor
public class VehiculeCont {    IVehiculeServ vehiculeServ;

    @GetMapping("/all")
    public String getAllVehicules() {
        return vehiculeServ.retrieveAllVehicules().toString();
    }
    @PostMapping("/add")
    public String addVehicule(Vehicule vehicule) {
        return vehiculeServ.addVehicule(vehicule).toString();
    }
    @PostMapping("/update")
    public String updateVehicule(Vehicule vehicule) {
        return vehiculeServ.updateVehicule(vehicule).toString();
    }
    @GetMapping("/get/{id}")
    public String getVehicule(@PathVariable Long id) {
        return vehiculeServ.retrieveVehicule(id).toString();
    }
    @DeleteMapping("/delete/{id}")
    public String deleteVehicule(@PathVariable Long id) {
        vehiculeServ.removeVehicule(id);
        return "Vehicule with id " + id + " has been deleted.";
    }
    @PostMapping("/addAll")
    public String addVehicules(@RequestBody List<Vehicule> vehicules) {
        return vehiculeServ.addVehicules(vehicules).toString();
    }
}
