package com.example.clase7springdata.controller;

import com.example.clase7springdata.dto.UsuarioDTO;
import com.example.clase7springdata.model.Usuario;
import com.example.clase7springdata.service.UsuarioService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/usuario")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping
    public Usuario crearUsuario(@RequestBody Usuario usuario) {
        usuarioService.guardarUsuario(usuario);
        return usuario;
    }

    @GetMapping
    public String health() {
        return "OK";
    }

    @GetMapping
    public ResponseEntity<List<UsuarioDTO>> listarUsuarios() {
        List<UsuarioDTO> usuarios = usuarioService.listarUsuarios();
        return ResponseEntity.ok(usuarios);
    }

    @GetMapping("/{correo}")
    public ResponseEntity<List<UsuarioDTO>> obtenerUsuarioPorCorreo(@PathVariableString correo) {
        UsuarioDTO usuario = usuarioService.buscarUsuarioPorCorreo(correo);

        if (usuario == null) {
            return ResponseEntity.error()???
        }
        return ResponseEntity.ok(usuario);
    }
}
