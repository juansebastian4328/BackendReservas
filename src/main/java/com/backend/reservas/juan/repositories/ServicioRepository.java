package com.backend.reservas.juan.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.backend.reservas.juan.models.entities.Servicio;

public interface ServicioRepository extends JpaRepository<Servicio,Long> {

}
