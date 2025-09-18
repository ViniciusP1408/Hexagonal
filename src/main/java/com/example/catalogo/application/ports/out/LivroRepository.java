package com.example.catalogo.application.ports.out;

import com.example.catalogo.domain.Livro;

import java.util.List;
import java.util.Optional;

public interface LivroRepository {
    Livro save(Livro livro);
    Optional<Livro> findById(Long id);
    List<Livro> findAll();
}
