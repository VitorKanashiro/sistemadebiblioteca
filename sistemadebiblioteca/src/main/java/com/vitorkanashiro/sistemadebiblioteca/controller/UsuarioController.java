package com.vitorkanashiro.sistemadebiblioteca.controller;

import com.vitorkanashiro.sistemadebiblioteca.entity.Usuario;
import com.vitorkanashiro.sistemadebiblioteca.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public Usuario cadastrarUsuario(@RequestBody Usuario usuario) {
        return usuarioService.criarUsuario(usuario);
    }

    @GetMapping
    public List<Usuario> listarUsuarios() {
        return usuarioService.listarUsuarios();
    }

    @GetMapping("/{id}")
    public Usuario buscarUsuario(@PathVariable("id") Long idUsuario) {
        return usuarioService.buscarUsuarioPorId(idUsuario);
    }

    @PutMapping("/{id}")
    public Usuario atualizarUsuario(@PathVariable("id") Long idUsuario, @RequestBody Usuario usuario) {
        return usuarioService.editarUsuario(idUsuario, usuario);
    }

    @DeleteMapping("/{id}")
    public void deletarUsuario(@PathVariable("id") Long idUsuario) {
        usuarioService.excluirUsuario(idUsuario);
    }

}
