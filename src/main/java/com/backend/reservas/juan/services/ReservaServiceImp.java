package com.backend.reservas.juan.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.backend.reservas.juan.exceptions.BadRequestException;
import com.backend.reservas.juan.exceptions.ResourceNotFoundException;
import com.backend.reservas.juan.models.dtos.ReservaRequestDTO;
import com.backend.reservas.juan.models.entities.Cliente;
import com.backend.reservas.juan.models.entities.Empleado;
import com.backend.reservas.juan.models.entities.Reserva;
import com.backend.reservas.juan.models.entities.Servicio;
import com.backend.reservas.juan.repositories.ClienteRepository;
import com.backend.reservas.juan.repositories.EmpleadoRepository;
import com.backend.reservas.juan.repositories.ReservaRepository;
import com.backend.reservas.juan.repositories.ServicioRepository;

import jakarta.transaction.Transactional;

@Service
public class ReservaServiceImp {

    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private EmpleadoRepository empleadoRepository;

    @Autowired
    private ServicioRepository servicioRepository;

    @Autowired
    private EmailService emailService;

    public List<Reserva> findAll() {
        return reservaRepository.findAll();
    }

    public Optional<Reserva> findById(Long id) {
        return reservaRepository.findById(id);
    }

    @Transactional
    public Reserva save(ReservaRequestDTO dto) {
        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrada con id: " + dto.getClienteId()));
        Empleado empleado = empleadoRepository.findById(dto.getEmpleadoId())
                .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrada con id: " + dto.getClienteId()));
        Servicio servicio = servicioRepository.findById(dto.getServicioId())
                .orElseThrow(() -> new ResourceNotFoundException("Servicio no encontrada con id: " + dto.getClienteId()));

        boolean existeReserva = reservaRepository.existsByEmpleadoIdAndFechaHora(
                dto.getEmpleadoId(),
                dto.getFechaHora()
        );

        if (existeReserva) {
            throw new BadRequestException("El empleado ya tiene una cita en esa fecha/hora");
        }

        Reserva reserva = new Reserva(cliente, empleado, servicio, dto.getFechaHora(), dto.getEstado());
        
        reservaRepository.save(reserva);        

        emailService.enviarCorreo(reserva.getCliente().getCorreo(), "Confirmacion de reserva 💇‍♀️", "Su reserva para el servicio " + reserva.getServicio().getNombre() + " ha sido confirmada para la fecha y hora: " + reserva.getFechaHora());

        return reserva;
    }

    @Transactional
    public Reserva actualizarReserva(Long id, ReservaRequestDTO dto) {
        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reserva no encontrada con id: " + id));
        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontradao con id: " + dto.getClienteId()));
        Empleado empleado = empleadoRepository.findById(dto.getEmpleadoId())
                .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado con id: " + dto.getEmpleadoId()));
        Servicio servicio = servicioRepository.findById(dto.getServicioId())
                .orElseThrow(() -> new ResourceNotFoundException("Servicio no encontrado con id: " + dto.getServicioId()));

        boolean existeReserva = reservaRepository.existsByEmpleadoIdAndFechaHoraAndIdNot(
                dto.getEmpleadoId(),
                dto.getFechaHora(),
                id
        );

        if (existeReserva) {
            throw new BadRequestException("El empleado ya tiene una cita en esa fecha/hora");
        }

        reserva.setCliente(cliente);
        reserva.setEmpleado(empleado);
        reserva.setServicio(servicio);
        reserva.setFechaHora(dto.getFechaHora());
        reserva.setEstado(dto.getEstado());

        return reservaRepository.save(reserva);
    }

    public void delete(Long id) {

        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reserva no encontrada con id: " + id));

        reservaRepository.deleteById(id);

        emailService.enviarCorreo(reserva.getCliente().getCorreo(), "Cancelación de reserva 💇‍♀️", "Su reserva para el servicio " + reserva.getServicio().getNombre() + " ha sido cancelada para la fecha y hora: " + reserva.getFechaHora());
    }
}