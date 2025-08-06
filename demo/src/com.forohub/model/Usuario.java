package com.forohub.model;

import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String login;

    private String contrasena;

    public Usuario() {
    }

    public Usuario(String login, String contrasena) {
        this.login = login;
        this.contrasena = contrasena;
    }

    public Long getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public String getContrasena() {
        return contrasena;
    }
}