package com.example.clase7springdata.service;


import com.example.clase7springdata.dto.UsuarioDTO;
import com.example.clase7springdata.model.Usuario;
import com.example.clase7springdata.repository.IUsuarioRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UsuarioService  {

    // Porque se usa la interfaz y no la clase? 8:08 pm revisar respuesta del profe
    @Autowired
    private IUsuarioRepository usuarioRepository;

    // El retorno debe ser DTO
    public Usuario guardarUsuario(Usuario usuario) {
        return usuarioRepository.save(guardar);
    }

    public List<UsuarioDTO> listarUsuariosDTO(Usuario usuario) {
        return usuarioRepository.listar()
                .stream()
                .map(usuario -> new UsuarioDTO(usuario.getNombre(),usuario.getCorreo()))
                .collect(Collectors.toList());
    }

    public UsuarioDTO buscarUsuarioPorCorreo(String correo) {
        Optional<Usuario> usuario = usuarioRepository.buscarPorCorreo(correo); // AGREGAR el orElse del optional ????? TODO
        return new UsuarioDTO(usuario.getNombre(),usuario.getCorreo());
    }
}
