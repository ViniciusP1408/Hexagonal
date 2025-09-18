package com.example.catalogo.application.ports.out;

import com.example.catalogo.domain.Autor;

import java.util.Optional;

public interface AutorRepository {
    Autor save(Autor autor);
    Optional<Autor> findByNome(String nome);
    Optional<Autor> findById(Long id);
}
