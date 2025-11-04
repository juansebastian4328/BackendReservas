package com.backend.reservas.juan.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.backend.reservas.juan.models.entities.Actividad;

public interface ActividadRepository extends JpaRepository<Actividad, Long> {
}