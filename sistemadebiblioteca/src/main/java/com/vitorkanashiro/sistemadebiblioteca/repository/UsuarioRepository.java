package com.vitorkanashiro.sistemadebiblioteca.repository;

import com.vitorkanashiro.sistemadebiblioteca.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends
        JpaRepository<Usuario, Long> {
}
