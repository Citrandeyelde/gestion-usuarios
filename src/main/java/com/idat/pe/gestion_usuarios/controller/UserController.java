package com.idat.pe.gestion_usuarios.controller;


import com.idat.pe.gestion_usuarios.model.Usuario;
import com.idat.pe.gestion_usuarios.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios") // Ruta base para el recurso
@CrossOrigin(origins = "*")   // Útil si vas a conectar un frontend después
public class UserController {

    @Autowired
    private UsuarioService usuarioService;

    // 1. Obtener todos los usuarios
    @GetMapping
    public List<Usuario> listar() {
        return usuarioService.ObtenerUsuarios();
    }

    // 2. Obtener un usuario por ID
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> obtenerPorId(@PathVariable Integer id) {
        Usuario usuario = usuarioService.ObtenerUsuarioporId(id);
        if (usuario != null) {
            return ResponseEntity.ok(usuario);
        }
        return ResponseEntity.notFound().build();
    }

    // 3. Crear un nuevo usuario
    @PostMapping
    public ResponseEntity<String> crear(@RequestBody Usuario usuario) {
        usuarioService.CrearUsuario(usuario);
        return new ResponseEntity<>("nuevoUsuario creado", HttpStatus.CREATED);
    }

    // 4. Actualizar un usuario
    @PutMapping("/{id}")
    public ResponseEntity<String> actualizar(@PathVariable Integer id, @RequestBody Usuario usuario) {
        Usuario usuarioExistente = usuarioService.ObtenerUsuarioporId(id);
        if (usuarioExistente != null) {
            usuario.setIduser(id);
            usuarioService.ActualizarUsuario(usuario);// Aseguramos que se actualice el registro correcto
            return ResponseEntity.ok("actualizadoo");
        }
        return ResponseEntity.notFound().build();
    }

    // 5. Eliminar un usuario
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        if (usuarioService.ObtenerUsuarioporId(id) != null) {
            usuarioService.BorrarUsuario(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}