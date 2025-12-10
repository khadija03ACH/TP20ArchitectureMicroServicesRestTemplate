package com.example.clientservice.services;

import com.example.clientservice.entities.Client;
import com.example.clientservice.repositories.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientService {
    @Autowired
    private ClientRepository repo;

    public List<Client> findAll() { return repo.findAll(); }

    public Client findById(Long id) throws Exception {
        return repo.findById(id).orElseThrow(() -> new Exception("Client non trouvé: " + id));
    }

    public Client addClient(Client c) { return repo.save(c); }
}