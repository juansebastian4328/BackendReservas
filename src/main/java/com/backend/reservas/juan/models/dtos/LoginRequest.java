package com.backend.reservas.juan.models.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class LoginRequest {

    @NotBlank(message = "El email no puede estar vacío")
    @Email(message = "Debe ser un correo válido")
    private String email;

    @NotBlank(message = "La contraseña no puede estar vacía")
    private String password;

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
}