package com.example.catalogo.application.ports.in;

import com.example.catalogo.domain.Livro;

import java.util.List;

public interface ListarLivrosUseCase {
    List<Livro> listarTodos();
}
