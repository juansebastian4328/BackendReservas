package com.backend.reservas.juan.controllers;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backend.reservas.juan.services.EmailService;
import com.backend.reservas.juan.services.PasswordResetService;

@RestController
@RequestMapping("/password")
public class PasswordController {

    @Autowired
    private PasswordResetService passwordResetService;

    @Autowired
    private EmailService emailService;

    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(@RequestBody Map<String, String> body){
        String email = body.get("email");
        String token = passwordResetService.generarToken(email);

        String resetLink = "http://localhost:4200/password/reset-password?token=" + token; //simular url frontend
        String message = "Hola!\n\nHemos recibido una solicitud para restablecer tu contraseña.\n\n"
                   + "Haz clic en el siguiente enlace para continuar:\n" + resetLink
                   + "\n\nSi no solicitaste esto, ignora este correo.";

        emailService.enviarCorreo(email, "Restablecimiento de contraseña", message);
        
        return ResponseEntity.ok(Map.of("message", "Token generado y enviado al correo","token", token));
    }

    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(@RequestBody Map<String, String> body){
        String token = body.get("token");
        String newPassword = body.get("password");

        passwordResetService.resetPassword(token, newPassword);
        return ResponseEntity.ok(Map.of("message", "Contraseña restablecida con éxito"));
    }
}
