package com.backend.reservas.juan.repositories;

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.backend.reservas.juan.models.entities.Token;

public interface RefreshTokenRepository extends JpaRepository<Token, Long> {
    @Modifying
    @Query("DELETE FROM Token r WHERE r.createdAt < :limite")
    int deleteByCreatedAtBefore(LocalDateTime limite);
}
