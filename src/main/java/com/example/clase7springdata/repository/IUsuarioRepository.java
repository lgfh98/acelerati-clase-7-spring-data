package com.example.clase7springdata.repository;

import com.example.clase7springdata.model.Usuario;

import java.util.List;

public interface IUsuarioRepository {

    Usuario guardar(Usuario usuario);
    List<Usuario> listar();
    Usuario buscarPorCorreo(String correo);
    Usuario eliminarPorCorreo(String correo);
}
