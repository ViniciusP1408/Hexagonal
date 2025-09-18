package com.example.catalogo.application.ports.in;

import com.example.catalogo.domain.Livro;

import java.util.Optional;

public interface BuscarLivroPorIdUseCase {
    Optional<Livro> buscarPorId(Long id);
}
