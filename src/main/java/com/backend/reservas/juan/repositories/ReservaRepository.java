package com.backend.reservas.juan.repositories;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.backend.reservas.juan.models.dtos.ReservaResponseDTO;
import com.backend.reservas.juan.models.entities.Reserva;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    boolean existsByEmpleadoIdAndFechaHora(Long empleadoId, LocalDateTime fecha);
    List<ReservaResponseDTO> findByEstado(String estado);
    List<ReservaResponseDTO> findByFechaHoraBetweenAndEstado(LocalDateTime inicio, LocalDateTime fin, String estado);
    boolean existsByEmpleadoIdAndFechaHoraAndIdNot(Long empleadoId, LocalDateTime fecha, Long id);
}
