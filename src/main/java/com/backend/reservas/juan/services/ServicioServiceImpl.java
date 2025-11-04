package com.backend.reservas.juan.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.backend.reservas.juan.models.entities.Servicio;
import com.backend.reservas.juan.repositories.ServicioRepository;

@Service
public class ServicioServiceImpl implements ServicioService {
    
    @Autowired
    private ServicioRepository servicioRepository;

    @Override
    public List<Servicio> findAll() {
        return servicioRepository.findAll();
    }

    @Override
    public Optional<Servicio> findById(Long id) {
        return servicioRepository.findById(id);
    }

    @Override
    public Servicio save(Servicio servicio) {
        return servicioRepository.save(servicio);
    }

    @Override
    public void delete(Long id) {
        servicioRepository.deleteById(id);
    }
}
