package com.backend.reservas.juan.services;

import org.springframework.stereotype.Service;

import com.backend.reservas.juan.models.dtos.ReservaResponseDTO;
import com.backend.reservas.juan.models.entities.Reserva;

@Service
public class ReservaMapper {

    public ReservaResponseDTO toDto(Reserva reserva) {
        return new ReservaResponseDTO(
                reserva.getId(),
                reserva.getCliente().getId(),
                reserva.getCliente().getNombre(),
                reserva.getCliente().getCorreo(),
                reserva.getCliente().getTelefono(),
                reserva.getEmpleado().getId(),
                reserva.getEmpleado().getNombre(),
                reserva.getEmpleado().getRol(),
                reserva.getEmpleado().getTelefono(),
                reserva.getServicio().getId(),
                reserva.getServicio().getNombre(),
                reserva.getServicio().getDuracionMin(),
                reserva.getServicio().getPrecio(),
                reserva.getFechaHora(),
                reserva.getEstado());
    }
}
