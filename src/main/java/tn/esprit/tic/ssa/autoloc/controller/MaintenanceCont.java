package tn.esprit.tic.ssa.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.ssa.autoloc.domain.Maintenance;
import tn.esprit.tic.ssa.autoloc.service.IMaintenanceServ;

import java.util.List;

@RestController
@RequestMapping("/maintenance")
@AllArgsConstructor
public class MaintenanceCont {    IMaintenanceServ maintenanceServ;

    @GetMapping("/all")
    public String getAllMaintenances() {
        return maintenanceServ.retrieveAllMaintenances().toString();
    }
    @PostMapping("/add")
    public String addMaintenance(Maintenance maintenance) {
        return maintenanceServ.addMaintenance(maintenance).toString();
    }
    @PostMapping("/update")
    public String updateMaintenance(Maintenance maintenance) {
        return maintenanceServ.updateMaintenance(maintenance).toString();
    }
    @GetMapping("/get/{id}")
    public String getMaintenance(@PathVariable Long id) {
        return maintenanceServ.retrieveMaintenance(id).toString();
    }
    @DeleteMapping("/delete/{id}")
    public String deleteMaintenance(@PathVariable Long id) {
        maintenanceServ.removeMaintenance(id);
        return "Maintenance with id " + id + " has been deleted.";
    }
    @PostMapping("/addAll")
    public String addMaintenances(@RequestBody List<Maintenance> maintenances) {
        return maintenanceServ.addMaintenances(maintenances).toString();
    }
}
