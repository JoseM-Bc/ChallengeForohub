package com.forohub.controller;

import com.forohub.dto.DatosAutenticacionUsuario;
import com.forohub.seguridad.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class AutenticacionController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;

    @PostMapping
    public ResponseEntity<String> autenticarUsuario(@RequestBody DatosAutenticacionUsuario datos) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(datos.login(), datos.contrasena()));

        var usuario = (User) authentication.getPrincipal();
        var token = tokenService.generarToken(usuario.getUsername());

        return ResponseEntity.ok(token);
    }
}
