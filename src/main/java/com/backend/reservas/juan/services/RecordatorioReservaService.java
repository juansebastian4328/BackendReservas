package com.backend.reservas.juan.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.backend.reservas.juan.models.dtos.ReservaResponseDTO;
import com.backend.reservas.juan.repositories.ReservaRepository;

@Service
public class RecordatorioReservaService {

    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired
    private JavaMailSender mailSender;

    @Scheduled(cron = "0 0 8 * * ?")
    public void enviarRecordatorios() {
        LocalDate mañana = LocalDate.now().plusDays(1);

        List<ReservaResponseDTO> citas = reservaRepository.findByFechaHoraBetweenAndEstado(
                mañana.atStartOfDay(),
                mañana.plusDays(1).atStartOfDay(),
                "Pendiente");

        for (ReservaResponseDTO cita : citas) {
            try {
                SimpleMailMessage mensaje = new SimpleMailMessage();
                mensaje.setTo(cita.getClienteCorreo());
                mensaje.setSubject("Recordatorio de cita - Salón de Belleza");
                mensaje.setText(String.format("""
                        Hola %s, 🌸

                        Te recordamos que tienes una cita programada para el %s a las %s.

                        Servicio: %s
                        Profesional: %s

                        ¡Te esperamos!

                        — Equipo del Salón 💅
                        """,
                        cita.getClienteNombre(),
                        cita.getFechaHora().toLocalDate(),
                        cita.getFechaHora().toLocalTime(),
                        cita.getServicioNombre(),
                        cita.getEmpleadoNombre()));

                mailSender.send(mensaje);
                System.out.println("📩 Recordatorio enviado a: " + cita.getClienteCorreo());
            } catch (Exception e) {
                System.err.println(
                        "⚠️ Error enviando recordatorio a " + cita.getClienteCorreo() + ": " + e.getMessage());
            }
        }
    }
}
