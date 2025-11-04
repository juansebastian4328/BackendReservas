package com.backend.reservas.juan.services;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.backend.reservas.juan.repositories.RefreshTokenRepository;


@Service
public class TokenCleanupService {

    @Autowired
    private RefreshTokenRepository refreshTokenRepository;

    @Scheduled(cron = "0 0 0 * * ?")
    @Transactional
    public void eliminarTokensExpirados() {
        LocalDateTime limite = LocalDateTime.now().minusDays(8);
        int eliminados = refreshTokenRepository.deleteByCreatedAtBefore(limite);
        if (eliminados > 0) {
            System.out.println("Tokens expirados eliminados: " + eliminados);
        } else {
            System.out.println("✅ No hay tokens expirados para eliminar.");
        }
    }
}