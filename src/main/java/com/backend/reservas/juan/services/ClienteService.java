package com.backend.reservas.juan.services;

import java.util.List;
import java.util.Optional;

import com.backend.reservas.juan.models.entities.Cliente;

public interface ClienteService {

    List<Cliente> findAll();

    Optional<Cliente> findById(Long id);

    Cliente save(Cliente cliente);

    void deleteById(long id);
}
