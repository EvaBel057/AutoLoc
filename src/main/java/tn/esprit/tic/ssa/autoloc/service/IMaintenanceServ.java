package tn.esprit.tic.ssa.autoloc.service;

import tn.esprit.tic.ssa.autoloc.domain.Maintenance;

import java.util.List;

public interface IMaintenanceServ {
    List<Maintenance> retrieveAllMaintenances();
    Maintenance addMaintenance(Maintenance c);
    Maintenance updateMaintenance(Maintenance c);
    Maintenance retrieveMaintenance(Long idMaintenance);
    void removeMaintenance(Long idMaintenance);
    List<Maintenance> addMaintenances (List<Maintenance> maintenances);
}
