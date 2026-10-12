package tn.esprit.tic.ssa.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.ssa.autoloc.domain.Equipement;
import tn.esprit.tic.ssa.autoloc.service.IEquipementServ;

import java.util.List;

@RestController
@RequestMapping("/equipement")
@AllArgsConstructor
public class EquipementCont {    IEquipementServ equipementServ;

    @GetMapping("/all")
    public String getAllEquipements() {
        return equipementServ.retrieveAllEquipements().toString();
    }
    @PostMapping("/add")
    public String addEquipement(Equipement equipement) {
        return equipementServ.addEquipement(equipement).toString();
    }
    @PostMapping("/update")
    public String updateEquipement(Equipement equipement) {
        return equipementServ.updateEquipement(equipement).toString();
    }
    @GetMapping("/get/{id}")
    public String getEquipement(@PathVariable Long id) {
        return equipementServ.retrieveEquipement(id).toString();
    }
    @DeleteMapping("/delete/{id}")
    public String deleteEquipement(@PathVariable Long id) {
        equipementServ.removeEquipement(id);
        return "Equipement with id " + id + " has been deleted.";
    }
    @PostMapping("/addAll")
    public String addEquipements(@RequestBody List<Equipement> equipements) {
        return equipementServ.addEquipements(equipements).toString();
    }
}
