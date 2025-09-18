package com.example.catalogo.application.services;

import com.example.catalogo.application.ports.in.CadastrarLivroUseCase;
import com.example.catalogo.application.ports.out.AutorRepository;
import com.example.catalogo.application.ports.out.LivroRepository;
import com.example.catalogo.domain.Autor;
import com.example.catalogo.domain.Livro;

import java.util.Objects;

public class CadastrarLivroService implements CadastrarLivroUseCase {
    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;

    public CadastrarLivroService(LivroRepository livroRepository, AutorRepository autorRepository) {
        this.livroRepository = Objects.requireNonNull(livroRepository);
        this.autorRepository = Objects.requireNonNull(autorRepository);
    }

    @Override
    public Livro cadastrar(Livro livro) {
        // garantir autor persistido (por nome)
        Autor autor = livro.getAutor();
        Autor persistedAutor = autorRepository.findByNome(autor.getNome())
                .orElseGet(() -> autorRepository.save(new Autor(autor.getNome())));
        livro.setAutor(persistedAutor);
        return livroRepository.save(livro);
    }
}
