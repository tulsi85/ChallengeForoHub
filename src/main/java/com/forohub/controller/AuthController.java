package com.forohub.controller;

import com.forohub.dto.LoginRequest;
import com.forohub.dto.UsuarioDTO;
import com.forohub.entity.Usuario;
import com.forohub.security.JwtService;
import com.forohub.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private JwtService jwtService;

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody @Valid LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.email(),
                        request.password()
                )
        );

        UserDetails user = usuarioService.loadUserByUsername(request.email());
        String jwtToken = jwtService.generateToken(user);

        Map<String, String> response = Map.of(
                "token", jwtToken,
                "tipo", "Bearer",
                "email", user.getUsername()
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping("/registro")
    public ResponseEntity<Map<String, String>> registrarUsuario(@RequestBody @Valid UsuarioDTO usuarioDTO) {
        Usuario usuario = usuarioService.registrarUsuario(usuarioDTO);

        Map<String, String> response = Map.of(
                "mensaje", "Usuario registrado exitosamente",
                "id", usuario.getId().toString(),
                "nombre", usuario.getNombre(),
                "email", usuario.getEmail()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
