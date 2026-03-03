package com.rodrigoguzman.tt_variety_store.service;

import java.util.List;

import com.rodrigoguzman.tt_variety_store.dto.ClientDTO;
import com.rodrigoguzman.tt_variety_store.model.Client;

public interface IClientService {
    ClientDTO createClient(Client client);

    List<ClientDTO> getAllClients();

    ClientDTO getClientByID(Long id);

    ClientDTO updateClient(Long id, Client client);

    void deleteClient(Long id);
}
