package com.idat.pe.gestion_usuarios.services;

import com.idat.pe.gestion_usuarios.model.Usuario;
import jakarta.persistence.criteria.CriteriaBuilder;

import java.util.List;

public interface UsuarioServiceImpl {
    //crear

    void CrearUsuario(Usuario user);

    //leer

    List<Usuario> ObtenerUsuarios();

    //update

    void ActualizarUsuario(Usuario user);

    //borrar

    void BorrarUsuario (Integer id);

    //obtener
    Usuario ObtenerUsuarioporId(Integer id);
}
