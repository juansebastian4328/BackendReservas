package com.backend.reservas.juan.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.backend.reservas.juan.models.dtos.UsuarioRequestDTO;
import com.backend.reservas.juan.models.dtos.UsuarioResponseDto;
import com.backend.reservas.juan.models.entities.Usuario;
import com.backend.reservas.juan.repositories.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private EmailService emailService;

    public Usuario findById(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    public Page<UsuarioResponseDto> listarUsuarios(Pageable pageable) {
        Page<Usuario> usuarios = usuarioRepository.findAll(pageable);
        return usuarios.map(usuario -> new UsuarioResponseDto(usuario.getId(), usuario.getEmail(), usuario.getRol(),
                        usuario.isActivo(), usuario.getLastLogin()));
    }

    public Usuario registrarUsuario(UsuarioRequestDTO dto) {
        Usuario usuario = new Usuario();
        usuario.setEmail(dto.getEmail());
        usuario.setPassword(passwordEncoder.encode(dto.getPassword()));
        usuario.setRol(dto.getRol());

        usuarioRepository.save(usuario);

        emailService.enviarCorreo(usuario.getEmail(), "Bienvenido a nuestro sistema 💅", "Hola Gracias por preferirnos estamos orgullosos de que hagas parte de este proceso!");

        return usuario;
    }

    public void eliminarUsuario(Long id) {
        usuarioRepository.deleteById(id);
    }

    public void activarUsuario(Long id) {
        Usuario u = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        u.setActivo(true);
        usuarioRepository.save(u);
    }
}
