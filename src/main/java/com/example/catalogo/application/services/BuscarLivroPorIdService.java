package com.example.catalogo.application.services;

import com.example.catalogo.application.ports.in.BuscarLivroPorIdUseCase;
import com.example.catalogo.application.ports.out.LivroRepository;
import com.example.catalogo.domain.Livro;

import java.util.Objects;
import java.util.Optional;

public class BuscarLivroPorIdService implements BuscarLivroPorIdUseCase {
    private final LivroRepository livroRepository;

    public BuscarLivroPorIdService(LivroRepository livroRepository) {
        this.livroRepository = Objects.requireNonNull(livroRepository);
    }

    @Override
    public Optional<Livro> buscarPorId(Long id) {
        return livroRepository.findById(id);
    }
}
