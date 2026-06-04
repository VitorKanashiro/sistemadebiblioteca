package com.vitorkanashiro.sistemadebiblioteca.repository;

import com.vitorkanashiro.sistemadebiblioteca.entity.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends
        JpaRepository<Livro, Long> {
}
