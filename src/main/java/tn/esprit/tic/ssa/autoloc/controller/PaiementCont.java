package tn.esprit.tic.ssa.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.ssa.autoloc.domain.Paiement;
import tn.esprit.tic.ssa.autoloc.service.IPaiementServ;

import java.util.List;

@RestController
@RequestMapping("/paiement")
@AllArgsConstructor
public class PaiementCont {    IPaiementServ paiementServ;

    @GetMapping("/all")
    public String getAllPaiements() {
        return paiementServ.retrieveAllPaiements().toString();
    }
    @PostMapping("/add")
    public String addPaiement(Paiement paiement) {
        return paiementServ.addPaiement(paiement).toString();
    }
    @PostMapping("/update")
    public String updatePaiement(Paiement paiement) {
        return paiementServ.updatePaiement(paiement).toString();
    }
    @GetMapping("/get/{id}")
    public String getPaiement(@PathVariable Long id) {
        return paiementServ.retrievePaiement(id).toString();
    }
    @DeleteMapping("/delete/{id}")
    public String deletePaiement(@PathVariable Long id) {
        paiementServ.removePaiement(id);
        return "Paiement with id " + id + " has been deleted.";
    }
    @PostMapping("/addAll")
    public String addPaiements(@RequestBody List<Paiement> paiements) {
        return paiementServ.addPaiements(paiements).toString();
    }
}
