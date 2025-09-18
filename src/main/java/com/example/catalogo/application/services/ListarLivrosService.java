package com.example.catalogo.application.services;

import com.example.catalogo.application.ports.in.ListarLivrosUseCase;
import com.example.catalogo.application.ports.out.LivroRepository;
import com.example.catalogo.domain.Livro;

import java.util.List;
import java.util.Objects;

public class ListarLivrosService implements ListarLivrosUseCase {
    private final LivroRepository livroRepository;

    public ListarLivrosService(LivroRepository livroRepository) {
        this.livroRepository = Objects.requireNonNull(livroRepository);
    }

    @Override
    public List<Livro> listarTodos() {
        return livroRepository.findAll();
    }
}
