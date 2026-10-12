package tn.esprit.tic.ssa.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.ssa.autoloc.domain.Contrat;
import tn.esprit.tic.ssa.autoloc.service.IContratServ;

import java.util.List;

@RestController
@RequestMapping("/contrat")
@AllArgsConstructor
public class ContratCont {    IContratServ contratServ;

    @GetMapping("/all")
    public String getAllContrats() {
        return contratServ.retrieveAllContrats().toString();
    }
    @PostMapping("/add")
    public String addContrat(Contrat contrat) {
        return contratServ.addContrat(contrat).toString();
    }
    @PostMapping("/update")
    public String updateContrat(Contrat contrat) {
        return contratServ.updateContrat(contrat).toString();
    }
    @GetMapping("/get/{id}")
    public String getContrat(@PathVariable Long id) {
        return contratServ.retrieveContrat(id).toString();
    }
    @DeleteMapping("/delete/{id}")
    public String deleteContrat(@PathVariable Long id) {
        contratServ.removeContrat(id);
        return "Contrat with id " + id + " has been deleted.";
    }
    @PostMapping("/addAll")
    public String addContrats(@RequestBody List<Contrat> contrats) {
        return contratServ.addContrats(contrats).toString();
    }
}
