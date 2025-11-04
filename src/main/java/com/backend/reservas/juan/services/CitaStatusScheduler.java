package com.backend.reservas.juan.services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.backend.reservas.juan.models.dtos.ReservaResponseDTO;
import com.backend.reservas.juan.repositories.ReservaRepository;


@Service
public class CitaStatusScheduler {

    @Autowired
    private ReservaRepository reservaRepository;

    @Scheduled(cron = "0 0 * * * ?") // Ejecuta cada hora en punto
    public void actualizarEstadosCitas() {
        LocalDateTime ahora = LocalDateTime.now();

        List<ReservaResponseDTO> reservasPendientes = reservaRepository.findByEstado("PENDIENTE");

        int actualizados = 0;

        for (ReservaResponseDTO reserva: reservasPendientes) {
            if (reserva.getFechaHora().isBefore(ahora)) {
                reserva.setEstado("COMPLETADA");
                actualizados++;
            }
        }
        System.out.println("Citas actualizadas a COMPLETADA: " + actualizados);
    }
}   

