package com.vitorkanashiro.sistemadebiblioteca.service;

import com.vitorkanashiro.sistemadebiblioteca.entity.Livro;
import com.vitorkanashiro.sistemadebiblioteca.entity.Status;
import com.vitorkanashiro.sistemadebiblioteca.entity.Usuario;
import com.vitorkanashiro.sistemadebiblioteca.repository.LivroRepository;
import com.vitorkanashiro.sistemadebiblioteca.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {

    private final LivroRepository livroRepository;
    private final UsuarioRepository usuarioRepository;

    public LivroService(LivroRepository livroRepository, UsuarioRepository usuarioRepository) {
        this.livroRepository = livroRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public Livro cadastrarLivro(Livro livro) {
        livro.setStatus(Status.DISPONIVEL);
        return livroRepository.save(livro);
    }

    public List<Livro> listarLivros() {
        return livroRepository.findAll();
    }

    public Livro buscarLivroPorId(Long id){
        return livroRepository.findById(id).orElseThrow(() -> new RuntimeException("Livro não encontrado!"));
    }

    public Livro editarLivro(Long id, Livro livro){
        return livroRepository.findById(id)
                .map(livroeditado -> {
                    livroeditado.setTitulo(livro.getTitulo());
                    livroeditado.setAutor(livro.getAutor());
                    return livroRepository.save(livroeditado);
                    })
                .orElseThrow(() -> new RuntimeException("Livro não encontrado!"));
    }

    public void excluirLivro(Long id){
        Livro livro = livroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livro não encontrado!"));
        livroRepository.delete(livro);
    }

    public void emprestarLivro(Long id, Long idUsuario) {

        Livro livro = livroRepository.findById(id).orElseThrow(() -> new RuntimeException("Livro não encontrado!"));

        Usuario usuario = usuarioRepository.findById(idUsuario).orElseThrow(() -> new RuntimeException("Usuário não encontrado!"));

        if (livro.getStatus() == Status.EMPRESTADO) {
            throw new RuntimeException("Esse livro já está emprestado!");
        }

        livro.setStatus(Status.EMPRESTADO);
        livro.setUsuarioAtual(usuario);

        livroRepository.save(livro);
    }

    public void devolverLivro(Long id) {

        Livro livro = livroRepository.findById(id).orElseThrow(() -> new RuntimeException("Livro não encontrado!"));

        if (livro.getStatus() == Status.DISPONIVEL){
            throw new RuntimeException("Esse livro já foi devolvido!");
        }

        livro.setStatus(Status.DISPONIVEL);
        livro.setUsuarioAtual(null);

        livroRepository.save(livro);
    }


}
