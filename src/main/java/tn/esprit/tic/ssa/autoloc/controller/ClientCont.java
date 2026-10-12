package tn.esprit.tic.ssa.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.ssa.autoloc.domain.Client;
import tn.esprit.tic.ssa.autoloc.service.IClientServ;

import java.util.List;

@RestController
@RequestMapping("/client")
@AllArgsConstructor
public class ClientCont {
    IClientServ clientServ;

    @GetMapping("/all")
    public String getAllClients() {
        return clientServ.retrieveAllClients().toString();
    }
    @PostMapping("/add")
    public String addClient(Client client) {
        return clientServ.addClient(client).toString();
    }
    @PostMapping("/update")
    public String updateClient(Client client) {
        return clientServ.updateClient(client).toString();
    }
    @GetMapping("/get/{id}")
    public String getClient(@PathVariable Long id) {
        return clientServ.retrieveClient(id).toString();
    }
    @DeleteMapping("/delete/{id}")
    public String deleteClient(@PathVariable Long id) {
        clientServ.removeClient(id);
        return "Client with id " + id + " has been deleted.";
    }
    @PostMapping("/addAll")
    public String addClients(@RequestBody List<Client> clients) {
        return clientServ.addClients(clients).toString();
    }
}
