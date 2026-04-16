package com.idat.pe.gestion_usuarios.model;

import jakarta.persistence.*;

@Table(name="usuario")
@Entity
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer iduser;
    String nombre;
    String apellido;
    Integer edad;

    public Usuario(Integer iduser, String nombre, String apellido, Integer edad) {
        this.iduser = iduser;
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
    }

    public Usuario() {
    }

    public Integer getIduser() {
        return iduser;
    }

    public void setIduser(Integer iduser) {
        this.iduser = iduser;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }
}
