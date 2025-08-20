package com.forohub.service;

import com.forohub.dto.UsuarioDTO;
import com.forohub.entity.Usuario;
import com.forohub.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UsuarioService implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Usuario registrarUsuario(UsuarioDTO usuarioDTO) {
        // Validar que el email no exista
        if (usuarioRepository.existsByEmail(usuarioDTO.email())) {
            throw new IllegalArgumentException("El email ya está registrado");
        }

        // Validar que el nombre no exista
        if (usuarioRepository.existsByNombre(usuarioDTO.nombre())) {
            throw new IllegalArgumentException("El nombre de usuario ya está en uso");
        }

        // Crear usuario
        Usuario usuario = new Usuario(
                usuarioDTO.nombre(),
                usuarioDTO.email(),
                passwordEncoder.encode(usuarioDTO.password())
        );

        return usuarioRepository.save(usuario);
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado con email: " + email));
    }
}