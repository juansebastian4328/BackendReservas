package com.backend.reservas.juan.services;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.backend.reservas.juan.models.entities.PasswordResetToken;
import com.backend.reservas.juan.models.entities.Usuario;
import com.backend.reservas.juan.repositories.PasswordResetTokenRepository;
import com.backend.reservas.juan.repositories.UsuarioRepository;

@Service
public class PasswordResetService {

    @Autowired
    private PasswordResetTokenRepository tokenRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public String generarToken(String email) {
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        PasswordResetToken token = new PasswordResetToken();
        token.setUsuario(usuario);
        token.setToken(UUID.randomUUID().toString());
        token.setExpirationDate(LocalDateTime.now().plusMinutes(15));

        tokenRepository.save(token);
        return token.getToken();
    }

    public void resetPassword(String tokenStr, String newPassword) {
        PasswordResetToken token = tokenRepository.findByToken(tokenStr)
                .orElseThrow(() -> new RuntimeException("Token inválido"));

        if (token.isUsed() || token.getExpirationDate().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Token inválido o expirado");
        }

        Usuario usuario = token.getUsuario();
        usuario.setPassword(passwordEncoder.encode(newPassword));
        token.setUsed(true);

        usuarioRepository.save(usuario);
        tokenRepository.save(token);
    }
}
