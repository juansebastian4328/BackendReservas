package com.backend.reservas.juan.services;

import java.util.List;
import java.util.Optional;

import com.backend.reservas.juan.models.entities.Servicio;

public interface ServicioService {

    List<Servicio> findAll();

    Optional<Servicio> findById(Long id);

    Servicio save(Servicio servicio);

    void delete(Long id);
}
