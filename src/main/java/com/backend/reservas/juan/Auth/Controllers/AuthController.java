package com.backend.reservas.juan.Auth.Controllers;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backend.reservas.juan.Auth.services.JwtService;
import com.backend.reservas.juan.models.dtos.ChangePasswordRequestDto;
import com.backend.reservas.juan.models.dtos.LoginRequest;
import com.backend.reservas.juan.models.dtos.LoginResponse;
import com.backend.reservas.juan.models.entities.Token;
import com.backend.reservas.juan.models.entities.Usuario;
import com.backend.reservas.juan.repositories.TokenRepository;
import com.backend.reservas.juan.repositories.UsuarioRepository;
import com.backend.reservas.juan.services.ActividadService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {

        @Autowired
        private TokenRepository tokenRepository;

        @Autowired
        private PasswordEncoder passwordEncoder;

        @Autowired
        private AuthenticationManager authenticationManager;

        @Autowired
        private JwtService jwtService;

        @Autowired
        private UsuarioRepository usuarioRepository;

        @Autowired
        private ActividadService actividadService;

        @PostMapping("/login")
        public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest req) {
                Authentication auth = authenticationManager.authenticate(
                                new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword()));

                UserDetails principal = (UserDetails) auth.getPrincipal();

                Usuario u = usuarioRepository.findByEmail(principal.getUsername())
                                .orElseThrow(() -> new RuntimeException("Usuario no encontrado tras autenticar"));

                if (u.getLastLogin() != null) {
                        Long diasInactivo = ChronoUnit.DAYS.between(u.getLastLogin(), LocalDateTime.now());
                        if (diasInactivo > 90) {
                                u.setActivo(false);
                                usuarioRepository.save(u);
                                throw new RuntimeException(
                                                "Usuario inactivo por más de 90 días, contacte con el administrador");
                        }
                }

                if (!u.isActivo()) {
                        throw new RuntimeException("Tu cuenta está inactiva. Contacta al administrador.");
                }

                String accessToken = jwtService.generarToken(principal, Map.of(
                                "rol", u.getRol().name()));

                String refreshToken = jwtService.generarRefreshToken(principal);

                u.setLastLogin(LocalDateTime.now());
                usuarioRepository.save(u);

                Token tokenEntity = new Token();
                tokenEntity.setToken(refreshToken);
                tokenEntity.setRevoked(false);
                tokenEntity.setUser(u);
                tokenRepository.save(tokenEntity);

                actividadService.registrarActividad(u, "LOGIN", "El usuario ha iniciado sesión");

                return ResponseEntity.ok(new LoginResponse(accessToken, refreshToken, u.getRol().name()));
        }

        @GetMapping("/me")
        public ResponseEntity<Usuario> me(Authentication auth) {
                UserDetails principal = (UserDetails) auth.getPrincipal();
                Usuario u = usuarioRepository.findByEmail(principal.getUsername())
                                .orElseThrow(() -> new RuntimeException("Usuario no encontrado tras autenticar"));
                return ResponseEntity.ok(u);
        }

        @PostMapping("/refresh")
        public ResponseEntity<LoginResponse> refresh(@RequestBody Map<String, String> req) {
                String refreshToken = req.get("refreshToken");

                Token tokenEntity = tokenRepository.findByToken(refreshToken)
                                .orElseThrow(() -> new RuntimeException("Refresh token no encontrado"));

                if (tokenEntity.isRevoked()) {
                        throw new RuntimeException("Refresh token ha sido revocado incia sesión de nuevo");
                }

                String username = jwtService.extractUsername(refreshToken);
                Usuario u = usuarioRepository.findByEmail(username)
                                .orElseThrow(() -> new RuntimeException("Usuario no encontrado tras autenticar"));

                UserDetails principal = User.withUsername(u.getEmail())
                                .password(u.getPassword())
                                .authorities("ROLE_" + u.getRol().name())
                                .build();

                if (!jwtService.isTokenValid(refreshToken, principal)) {
                        throw new RuntimeException("Refresh token inválido o expirado");
                }

                String newAccessToken = jwtService.generarRefreshToken(principal);

                return ResponseEntity.ok(new LoginResponse(newAccessToken, refreshToken, u.getRol().name()));
        }

        @PostMapping("/change-password")
        public ResponseEntity<String> changePassword(@Valid @RequestBody ChangePasswordRequestDto request,
                        Authentication authentication) {
                UserDetails principal = (UserDetails) authentication.getPrincipal();
                Usuario usuario = usuarioRepository.findByEmail(principal.getUsername())
                                .orElseThrow(() -> new RuntimeException("Usuario no encontrado tras autenticar"));

                if (!passwordEncoder.matches(request.getOldPassword(), usuario.getPassword())) {
                        return ResponseEntity.badRequest().body("La contraseña actual es incorrecta");
                }

                usuario.setPassword(passwordEncoder.encode(request.getNewPassword()));
                usuarioRepository.save(usuario);

                actividadService.registrarActividad(usuario, "CHANGE_PASSWORD", "El usuario ha cambiado su contraseña");

                return ResponseEntity.ok("Contraseña actualizada correctamente");
        }

        @PostMapping("/logout")
        public ResponseEntity<String> logout(@RequestBody Map<String, String> req, Authentication authentication) {
                String refreshToken = req.get("refreshToken");

                tokenRepository.findByToken(refreshToken).ifPresent(token -> {
                        token.setRevoked(true);
                        tokenRepository.save(token);
                });

                UserDetails principal = (UserDetails) authentication.getPrincipal();
                Usuario u = usuarioRepository.findByEmail(principal.getUsername())
                                .orElseThrow(() -> new RuntimeException("Usuario no encontrado tras autenticar"));

                actividadService.registrarActividad(u, "LOGOUT", "El usuario ha cerrado sesión");

                return ResponseEntity.ok("Sesión cerrada correctamente");
        }

        @PostMapping("/logout-all")
        public ResponseEntity<String> logoutAll(Authentication authentication) {
                UserDetails principal = (UserDetails) authentication.getPrincipal();

                List<Token> tokens = tokenRepository.findAllByUserEmail(principal.getUsername());
                tokens.forEach(t -> t.setRevoked(true));
                tokenRepository.saveAll(tokens);

                Usuario u = usuarioRepository.findByEmail(principal.getUsername())
                                .orElseThrow(() -> new RuntimeException("Usuario no encontrado tras autenticar"));
                actividadService.registrarActividad(u, "LOGOUT_ALL", "El usuario ha cerrado sesión en todos los dispositivos");

                return ResponseEntity.ok("Sesiones cerradas en todos los dispositivos");
        }
}