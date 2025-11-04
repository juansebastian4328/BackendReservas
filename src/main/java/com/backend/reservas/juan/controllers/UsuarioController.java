package com.backend.reservas.juan.controllers;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.backend.reservas.juan.models.dtos.UsuarioRequestDTO;
import com.backend.reservas.juan.models.dtos.UsuarioResponseDto;
import com.backend.reservas.juan.models.entities.Usuario;
import com.backend.reservas.juan.services.ActividadService;
import com.backend.reservas.juan.services.UsuarioService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private ActividadService actividadService;

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/listar")
    public ResponseEntity<Page<UsuarioResponseDto>> listarUsuarios(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        @RequestParam(defaultValue = "id") String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        Page<UsuarioResponseDto> usuarios = usuarioService.listarUsuarios(pageable);
        return ResponseEntity.ok(usuarios);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/registrar")
    public ResponseEntity<Usuario> registrarUsuario(@Valid @RequestBody UsuarioRequestDTO dto) {
        Usuario nuevoUsuario = usuarioService.registrarUsuario(dto);

        actividadService.registrarActividad(nuevoUsuario, "REGISTRO", "Se ha registrado un nuevo usuario con email: " + nuevoUsuario.getEmail());

        return ResponseEntity.ok(nuevoUsuario);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<String> eliminarUsuario(@PathVariable Long id) {
        Usuario usuario = usuarioService.findById(id);

        if (usuario == null) {
            return ResponseEntity.status(404).body("Usuario no encontrado");
        }
        usuarioService.eliminarUsuario(id);

        actividadService.registrarActividad(usuario, "ELIMINACION", "Se ha eliminado un usuario con ID: " + id);

        return ResponseEntity.ok("Usuario eliminado correctamente");
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/activar/{id}")
    public ResponseEntity<?> activarUsuario(@PathVariable Long id) {

        Usuario usuario = usuarioService.findById(id);

        if (usuario == null) {
            return ResponseEntity.status(404).body("Usuario no encontrado");
        }

        usuarioService.activarUsuario(id);

        actividadService.registrarActividad(usuario, "REACTIVACION", "Se ha reactivado un usuario con ID: " + id);
        return ResponseEntity.ok("Usuario reactivado correctamente");
    }
}
