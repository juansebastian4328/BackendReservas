package com.backend.reservas.juan.models.dtos;

import java.time.LocalDateTime;

import com.backend.reservas.juan.models.entities.Rol;

public class UsuarioResponseDto {
    
    public UsuarioResponseDto(Long id, String email, Rol rol, boolean activo, LocalDateTime lastLogin) {
        this.id = id;
        this.email = email;
        this.rol = rol;
        this.activo = activo;
        this.lastLogin = lastLogin;
    }

    private Long id;

    private String email;

    private Rol rol;

    private boolean activo = true;

    private LocalDateTime lastLogin;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public LocalDateTime getLastLogin() {
        return lastLogin;
    }
    
    public void setLastLogin(LocalDateTime lastLogin) {
        this.lastLogin = lastLogin;
    } 
}
