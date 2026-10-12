package tn.esprit.tic.ssa.autoloc.service;

import tn.esprit.tic.ssa.autoloc.domain.Employe;

import java.util.List;

public interface IEmployeServ {
    List<Employe> retrieveAllEmployes();
    Employe addEmploye(Employe c);
    Employe updateEmploye(Employe c);
    Employe retrieveEmploye(Long idEmploye);
    void removeEmploye(Long idEmploye);
    List<Employe> addEmployes (List<Employe> employes);
}
