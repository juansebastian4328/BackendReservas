package com.backend.reservas.juan.controllers;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backend.reservas.juan.models.dtos.ReservaRequestDTO;
import com.backend.reservas.juan.models.dtos.ReservaResponseDTO;
import com.backend.reservas.juan.models.entities.Reserva;
import com.backend.reservas.juan.services.ActividadService;
import com.backend.reservas.juan.services.ReservaMapper;
import com.backend.reservas.juan.services.ReservaServiceImp;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/reservas")
@CrossOrigin(origins = "*")
public class ReservaController {

    @Autowired
    private ReservaServiceImp reservaService;

    @Autowired
    private ActividadService actividadService;

    @Autowired
    private ReservaMapper reservaMapper;

    @GetMapping
    public List<ReservaResponseDTO> listarReservas() {
        return reservaService.findAll()
                .stream()
                .map(reservaMapper::toDto)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reserva> obtenerReserva(@PathVariable Long id) {
        Optional<Reserva> reserva = reservaService.findById(id);
        if (!reserva.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(reserva.orElseThrow());
    }

    @PostMapping
    public ResponseEntity<ReservaResponseDTO> crearReserva(@Valid @RequestBody ReservaRequestDTO reserva) {
        Reserva nueva = reservaService.save(reserva);

        actividadService.registrarActividad(null, "CREACION", "Se ha creado una nueva reserva con ID: " + nueva.getId());

        return ResponseEntity.ok(reservaMapper.toDto(nueva));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReservaResponseDTO> actualizarReserva(@PathVariable Long id, @Valid @RequestBody ReservaRequestDTO reservaRequest) {
        Reserva reservaActualizada = reservaService.actualizarReserva(id, reservaRequest);
        return ResponseEntity.ok(reservaMapper.toDto(reservaActualizada));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> eliminarReserva(@PathVariable Long id) {
        Optional<Reserva> reserva = reservaService.findById(id);
        if (!reserva.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        reservaService.delete(id);
        actividadService.registrarActividad(null, "ELIMINACION", "Se ha eliminado una reserva con ID: " + id);
        return ResponseEntity.ok(HttpStatus.NO_CONTENT);
    }
}
