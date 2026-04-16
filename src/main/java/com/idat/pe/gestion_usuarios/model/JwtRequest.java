package com.idat.pe.gestion_usuarios.model;
import java.io.Serializable;

public class JwtRequest implements Serializable {

    private static final long serialVersionUID = 592646583005150707L;

    private String username;
    private String password;

    // Constructor vacío necesario para la deserialización de JSON
    public JwtRequest() {
    }

    public JwtRequest(String username, String password) {
        this.setUsername(username);
        this.setPassword(password);
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}