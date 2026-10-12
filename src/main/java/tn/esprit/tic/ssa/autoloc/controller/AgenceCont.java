package tn.esprit.tic.ssa.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.ssa.autoloc.domain.Agence;
import tn.esprit.tic.ssa.autoloc.service.IAgenceServ;

import java.util.List;

@RestController
@RequestMapping("/agence")
@AllArgsConstructor
public class AgenceCont {    IAgenceServ agenceServ;

    @GetMapping("/all")
    public String getAllAgences() {
        return agenceServ.retrieveAllAgences().toString();
    }
    @PostMapping("/add")
    public String addAgence(Agence agence) {
        return agenceServ.addAgence(agence).toString();
    }
    @PostMapping("/update")
    public String updateAgence(Agence agence) {
        return agenceServ.updateAgence(agence).toString();
    }
    @GetMapping("/get/{id}")
    public String getAgence(@PathVariable Long id) {
        return agenceServ.retrieveAgence(id).toString();
    }
    @DeleteMapping("/delete/{id}")
    public String deleteAgence(@PathVariable Long id) {
        agenceServ.removeAgence(id);
        return "Agence with id " + id + " has been deleted.";
    }
    @PostMapping("/addAll")
    public String addAgences(@RequestBody List<Agence> agences) {
        return agenceServ.addAgences(agences).toString();
    }
}
