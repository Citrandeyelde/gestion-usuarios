package com.idat.pe.gestion_usuarios.services;


import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class JWTUserDetailsService implements UserDetailsService {

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Definimos un usuario local: "admin"
        if ("admin".equals(username)) {
            // El password es "password" encriptado con BCrypt
            String passwordEncriptado = new BCryptPasswordEncoder().encode("password123");

            return new User("admin", passwordEncriptado, new ArrayList<>());
        } else {
            throw new UsernameNotFoundException("Usuario local no encontrado: " + username);
        }
    }
}