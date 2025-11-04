package com.backend.reservas.juan.models.dtos;

import com.backend.reservas.juan.models.entities.Rol;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class UsuarioRequestDTO {

    public UsuarioRequestDTO(String email) {
        this.email = email;
    }
    
    public UsuarioRequestDTO() {
    }

    @NotBlank(message = "El nombre no puede estar vacío")
    @Email(message = "Debe ser un correo válido")
    private String email;

    @NotBlank(message = "La contraseña no puede estar vacía")
    private String password;

    @NotNull(message = "El rol no puede estar vacío")
    private Rol rol;

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public Rol getRol() {
        return rol;
    }
    public void setRol(Rol rol) {
        this.rol = rol;
    }
}
