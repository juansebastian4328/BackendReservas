package com.backend.reservas.juan.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.backend.reservas.juan.models.entities.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente,Long> {

}
