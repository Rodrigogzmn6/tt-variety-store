package com.rodrigoguzman.tt_variety_store.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rodrigoguzman.tt_variety_store.dto.ClientDTO;
import com.rodrigoguzman.tt_variety_store.exception.ResourceNotFoundException;
import com.rodrigoguzman.tt_variety_store.mapper.Mapper;
import com.rodrigoguzman.tt_variety_store.model.Client;
import com.rodrigoguzman.tt_variety_store.repository.IClientRepository;

@Service
public class ClientService implements IClientService {
    @Autowired
    IClientRepository clientRepository;

    @Override
    public ClientDTO createClient(Client client) {
        return Mapper.toDTO(clientRepository.save(client));
    }

    @Override
    public List<ClientDTO> getAllClients() {
        return clientRepository.findAll().stream().map(Mapper::toDTO).toList();
    }

    @Override
    public ClientDTO getClientByID(Long id) {
        return Mapper.toDTO(clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found with id: " + id)));
    }

    @Override
    public void deleteClient(Long id) {
        clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found with id: " + id));

        clientRepository.deleteById(id);
    }

    @Override
    public ClientDTO updateClient(Long id, Client client) {
        Client existingClient = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found with id: " + id));

        if (client.getName() != null && !client.getName().isEmpty())
            existingClient.setName(client.getName());

        if (client.getLastName() != null && !client.getLastName().isEmpty())
            existingClient.setLastName(client.getLastName());

        if (client.getDocumentNumber() != null && !client.getDocumentNumber().isEmpty())
            existingClient.setDocumentNumber(client.getDocumentNumber());

        if (client.getSells() != null && !client.getSells().isEmpty())
            existingClient.setSells(client.getSells());

        return Mapper.toDTO(clientRepository.save(existingClient));
    }
}