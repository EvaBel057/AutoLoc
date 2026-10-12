package tn.esprit.tic.ssa.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tic.ssa.autoloc.domain.Client;
import tn.esprit.tic.ssa.autoloc.repository.ClientRepo;

import java.util.List;
@AllArgsConstructor
@Service
public class ClientServ implements IClientServ {
    ClientRepo clientRepo;
    @Override
    public List<Client> retrieveAllClients() {
        return clientRepo.findAll();
    }

    @Override
    public Client addClient(Client c) {
        return clientRepo.save(c);
    }

    @Override
    public Client updateClient(Client c) {
        return clientRepo.save(c);
    }
    @Override
    public Client retrieveClient(Long idClient) {
        return clientRepo.findById(idClient).orElse(null);
    }

    @Override
    public void removeClient(Long idClient) {
        clientRepo.deleteById(idClient);
    }

    @Override
    public List<Client> addClients(List<Client> clients) {
        return clientRepo.saveAll(clients);
    }
}
