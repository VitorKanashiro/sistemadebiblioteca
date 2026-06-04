package com.vitorkanashiro.sistemadebiblioteca.controller;

import com.vitorkanashiro.sistemadebiblioteca.entity.Livro;
import com.vitorkanashiro.sistemadebiblioteca.service.LivroService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livros")
public class LivroController {

    private final LivroService livroService;

    public LivroController(LivroService livroService) {
        this.livroService = livroService;
    }

    @PostMapping
    public Livro cadastrarLivro(@RequestBody  Livro livro){
        return livroService.cadastrarLivro(livro);
    }

    @GetMapping
    public List<Livro> listarLivros(){
        return livroService.listarLivros();
    }

    @GetMapping("/{id}")
    public Livro bucarLivroPorId(@PathVariable Long id){
        return livroService.buscarLivroPorId(id);
    }

    @PutMapping("/{id}")
    public Livro editarLivro(@PathVariable Long id, @RequestBody Livro livro){
        return livroService.editarLivro(id, livro);
    }

    @DeleteMapping("/{id}")
    public void excluirLivro(@PathVariable Long id){
        livroService.excluirLivro(id);
    }

    @PutMapping("/{id}/emprestar/{idUsuario}")
    public String emprestarLivro(@PathVariable Long id, @PathVariable Long idUsuario){
        livroService.emprestarLivro(id, idUsuario);
        return "Livro emprestado com sucesso";
    }

    @PutMapping("/{id}/devolver")
    public String devolverLivro(@PathVariable Long id){
        livroService.devolverLivro(id);
        return "Livro devolvido com sucesso";
    }


}
