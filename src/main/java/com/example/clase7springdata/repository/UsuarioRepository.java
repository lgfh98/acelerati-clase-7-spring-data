package com.example.clase7springdata.repository;

import com.example.clase7springdata.model.Usuario;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UsuarioRepository implements IUsuarioRepository {

    private List<Usuario> usuarios = new ArrayList<Usuario>();

    @override
    public Usuario guardar(Usuario usuario) {
        usuarios.add(usuario);
        return usuario;
    }

    @override
    public List<Usuario> listar() {
        return usuarios;
    }

    @override
    public Optional<Usuario> buscarPorCorreo(String correo) {
        return usuarios.stream().filter(u -> u.getCorreo().equals(correo)).findFirst();
    }

    @override
    public Optional<Usuario> eliminarPorCorreo(String correo) {
        return usuarios.stream().filter(u -> u.getCorreo().equals(correo)).findFirst(); //TERMINAR esto zzz no se streams xd .removeIf(...)????
    }
}
