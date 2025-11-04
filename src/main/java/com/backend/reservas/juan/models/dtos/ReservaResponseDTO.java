package com.backend.reservas.juan.models.dtos;

import java.time.LocalDateTime;

public class ReservaResponseDTO {

    private Long id;

    private Long clienteId;
    private String clienteNombre;
    private String clienteCorreo;
    private String clienteTelefono;

    private Long empleadoId;
    private String empleadoNombre;
    private String empleadoRol;
    private String empleadoTelefono;

    private Long servicioId;
    private String servicioNombre;
    private Integer servicioDuracionMin;
    private Double servicioPrecio;

    private LocalDateTime fechaHora;
    private String estado;

    public ReservaResponseDTO(Long id,
            Long clienteId, String clienteNombre, String clienteCorreo, String clienteTelefono,
            Long empleadoId, String empleadoNombre, String empleadoRol, String empleadoTelefono,
            Long servicioId, String servicioNombre, Integer servicioDuracionMin, Double servicioPrecio,
            LocalDateTime fechaHora, String estado) {
        this.id = id;
        this.clienteId = clienteId;
        this.clienteNombre = clienteNombre;
        this.clienteCorreo = clienteCorreo;
        this.clienteTelefono = clienteTelefono;
        this.empleadoId = empleadoId;
        this.empleadoNombre = empleadoNombre;
        this.empleadoRol = empleadoRol;
        this.empleadoTelefono = empleadoTelefono;
        this.servicioId = servicioId;
        this.servicioNombre = servicioNombre;
        this.servicioDuracionMin = servicioDuracionMin;
        this.servicioPrecio = servicioPrecio;
        this.fechaHora = fechaHora;
        this.estado = estado;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public String getClienteNombre() {
        return clienteNombre;
    }

    public void setClienteNombre(String clienteNombre) {
        this.clienteNombre = clienteNombre;
    }

    public String getClienteCorreo() {
        return clienteCorreo;
    }

    public void setClienteCorreo(String clienteCorreo) {
        this.clienteCorreo = clienteCorreo;
    }

    public String getClienteTelefono() {
        return clienteTelefono;
    }

    public void setClienteTelefono(String clienteTelefono) {
        this.clienteTelefono = clienteTelefono;
    }

    public Long getEmpleadoId() {
        return empleadoId;
    }

    public void setEmpleadoId(Long empleadoId) {
        this.empleadoId = empleadoId;
    }

    public String getEmpleadoNombre() {
        return empleadoNombre;
    }

    public void setEmpleadoNombre(String empleadoNombre) {
        this.empleadoNombre = empleadoNombre;
    }

    public String getEmpleadoRol() {
        return empleadoRol;
    }

    public void setEmpleadoRol(String empleadoRol) {
        this.empleadoRol = empleadoRol;
    }

    public String getEmpleadoTelefono() {
        return empleadoTelefono;
    }

    public void setEmpleadoTelefono(String empleadoTelefono) {
        this.empleadoTelefono = empleadoTelefono;
    }

    public Long getServicioId() {
        return servicioId;
    }

    public void setServicioId(Long servicioId) {
        this.servicioId = servicioId;
    }

    public String getServicioNombre() {
        return servicioNombre;
    }

    public void setServicioNombre(String servicioNombre) {
        this.servicioNombre = servicioNombre;
    }

    public Integer getServicioDuracionMin() {
        return servicioDuracionMin;
    }

    public void setServicioDuracionMin(Integer servicioDuracionMin) {
        this.servicioDuracionMin = servicioDuracionMin;
    }

    public Double getServicioPrecio() {
        return servicioPrecio;
    }

    public void setServicioPrecio(Double servicioPrecio) {
        this.servicioPrecio = servicioPrecio;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
