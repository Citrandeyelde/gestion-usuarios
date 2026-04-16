package com.idat.pe.gestion_usuarios.services;

import com.idat.pe.gestion_usuarios.model.Usuario;
import com.idat.pe.gestion_usuarios.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UsuarioService implements UsuarioServiceImpl{
    @Autowired
    UsuarioRepository usuarioRepository;

    @Override
    public void CrearUsuario(Usuario user) {
        usuarioRepository.save(user);
        System.out.println("Usuario Creado");
    }

    @Override
    public List<Usuario> ObtenerUsuarios() {
        System.out.println("Usuarios Devuelto");
        return usuarioRepository.findAll();
    }

    @Override
    public void ActualizarUsuario(Usuario user) {
        usuarioRepository.save(user);
    }

    @Override
    public void BorrarUsuario(Integer id) {
        Usuario userdelete=ObtenerUsuarioporId(id);
        usuarioRepository.delete(userdelete);
    }

    @Override
    public Usuario ObtenerUsuarioporId(Integer id) {
        return usuarioRepository.findById(id).orElse(null);
    }
}
