package tn.esprit.tic.ssa.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tic.ssa.autoloc.domain.Employe;
import tn.esprit.tic.ssa.autoloc.repository.EmployeRepo;

import java.util.List;
@AllArgsConstructor
@Service
public class EmployeServ implements IEmployeServ {
    EmployeRepo employeRepo;
    @Override
    public List<Employe> retrieveAllEmployes() {
        return employeRepo.findAll();
    }

    @Override
    public Employe addEmploye(Employe c) {
        return employeRepo.save(c);
    }

    @Override
    public Employe updateEmploye(Employe c) {
        return employeRepo.save(c);
    }
    @Override
    public Employe retrieveEmploye(Long idEmploye) {
        return employeRepo.findById(idEmploye).orElse(null);
    }

    @Override
    public void removeEmploye(Long idEmploye) {
        employeRepo.deleteById(idEmploye);
    }

    @Override
    public List<Employe> addEmployes(List<Employe> employes) {
        return employeRepo.saveAll(employes);
    }
}
