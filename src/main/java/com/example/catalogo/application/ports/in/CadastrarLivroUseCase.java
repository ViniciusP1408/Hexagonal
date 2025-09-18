package com.example.catalogo.application.ports.in;

import com.example.catalogo.domain.Livro;

public interface CadastrarLivroUseCase {
    Livro cadastrar(Livro livro);
}
