package tn.esprit.tic.ssa.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tic.ssa.autoloc.domain.Maintenance;
import tn.esprit.tic.ssa.autoloc.repository.MaintenanceRepo;

import java.util.List;
@AllArgsConstructor
@Service
public class MaintenanceServ implements  IMaintenanceServ {
    MaintenanceRepo maintenanceRepo;
    @Override
    public List<Maintenance> retrieveAllMaintenances() {
        return maintenanceRepo.findAll();
    }

    @Override
    public Maintenance addMaintenance(Maintenance c) {
        return maintenanceRepo.save(c);
    }

    @Override
    public Maintenance updateMaintenance(Maintenance c) {
        return maintenanceRepo.save(c);
    }
    @Override
    public Maintenance retrieveMaintenance(Long idMaintenance) {
        return maintenanceRepo.findById(idMaintenance).orElse(null);
    }

    @Override
    public void removeMaintenance(Long idMaintenance) {
        maintenanceRepo.deleteById(idMaintenance);
    }

    @Override
    public List<Maintenance> addMaintenances(List<Maintenance> maintenances) {
        return maintenanceRepo.saveAll(maintenances);
    }
}
