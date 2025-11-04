package com.backend.reservas.juan.services;

import java.util.List;
import java.util.Optional;

import com.backend.reservas.juan.models.entities.Empleado;

public interface EmpleadoService {

    List<Empleado> findAll();

    Optional<Empleado> findById(Long id);

    Empleado save(Empleado empleado);

    void delete(Long id);
}
