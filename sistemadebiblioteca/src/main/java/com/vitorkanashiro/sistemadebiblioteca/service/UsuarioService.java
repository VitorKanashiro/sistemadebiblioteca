package com.vitorkanashiro.sistemadebiblioteca.service;

import com.vitorkanashiro.sistemadebiblioteca.entity.Usuario;
import com.vitorkanashiro.sistemadebiblioteca.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario criarUsuario(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    public Usuario buscarUsuarioPorId(Long idUsuario) {
        return usuarioRepository.findById(idUsuario).orElseThrow(() -> new RuntimeException("Usuário não encontrado!"));
    }

    public Usuario editarUsuario(Long idUsuario, Usuario usuario) {
        return usuarioRepository.findById(idUsuario)
                .map(usuarioEditado -> {
                    usuarioEditado.setNome(usuario.getNome());
                    return usuarioRepository.save(usuarioEditado);
                })
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado!"));
    }

    public void excluirUsuario(Long idUsuario) {
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado!"));
        usuarioRepository.delete(usuario);
    }
}
