package tn.esprit.tic.ssa.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.ssa.autoloc.domain.Employe;
import tn.esprit.tic.ssa.autoloc.service.IEmployeServ;

import java.util.List;

@RestController
@RequestMapping("/employe")
@AllArgsConstructor
public class EmployeCont {    IEmployeServ employeServ;

    @GetMapping("/all")
    public String getAllEmployes() {
        return employeServ.retrieveAllEmployes().toString();
    }
    @PostMapping("/add")
    public String addEmploye(Employe employe) {
        return employeServ.addEmploye(employe).toString();
    }
    @PostMapping("/update")
    public String updateEmploye(Employe employe) {
        return employeServ.updateEmploye(employe).toString();
    }
    @GetMapping("/get/{id}")
    public String getEmploye(@PathVariable Long id) {
        return employeServ.retrieveEmploye(id).toString();
    }
    @DeleteMapping("/delete/{id}")
    public String deleteEmploye(@PathVariable Long id) {
        employeServ.removeEmploye(id);
        return "Employe with id " + id + " has been deleted.";
    }
    @PostMapping("/addAll")
    public String addEmployes(@RequestBody List<Employe> employes) {
        return employeServ.addEmployes(employes).toString();
    }
}
