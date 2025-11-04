package com.backend.reservas.juan.controllers;

import java.util.List;
import java.util.Optional;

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

import com.backend.reservas.juan.models.entities.Servicio;
import com.backend.reservas.juan.services.ServicioServiceImpl;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/servicios")
@CrossOrigin(origins = "*")
public class ServicioController {

    @Autowired
    private ServicioServiceImpl servicioService;

    @GetMapping
    public List<Servicio> listarServicios() {
        return servicioService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Servicio> obtenerServicio(@PathVariable Long id) {
        Optional<Servicio> servicio = servicioService.findById(id);
        if (!servicio.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(servicio.orElseThrow());
    }

    @PostMapping
    public ResponseEntity<Servicio> crearServicio(@Valid @RequestBody Servicio servicio) {
        return ResponseEntity.ok(servicioService.save(servicio));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Servicio> actualizarServicio(@PathVariable Long id, @Valid @RequestBody Servicio servicio) {
        return servicioService.findById(id)
                .map(c -> {
                    servicio.setId(id);
                    return ResponseEntity.ok(servicioService.save(servicio));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> eliminarServicio(@PathVariable Long id) {
        Optional<Servicio> servicioDb = servicioService.findById(id);
        if (!servicioDb.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        servicioService.delete(id);
        return ResponseEntity.ok(HttpStatus.NO_CONTENT);
    }
}
