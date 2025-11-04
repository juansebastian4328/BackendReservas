package com.backend.reservas.juan.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.backend.reservas.juan.models.entities.Actividad;
import com.backend.reservas.juan.models.entities.Usuario;
import com.backend.reservas.juan.repositories.ActividadRepository;

@Service
public class ActividadService {

    @Autowired
    private ActividadRepository actividadRepository;

    public void registrarActividad(Usuario usuario, String accion, String descripcion) {
        Actividad actividad = new Actividad();
        actividad.setUsuario(usuario);
        actividad.setAccion(accion);
        actividad.setDescripcion(descripcion);
        actividadRepository.save(actividad);
    }
}