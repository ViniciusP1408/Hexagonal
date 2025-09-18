package com.example.catalogo.application.services;

import com.example.catalogo.application.ports.in.CadastrarLivroUseCase;
import com.example.catalogo.application.ports.out.AutorRepository;
import com.example.catalogo.application.ports.out.EmailService;
import com.example.catalogo.application.ports.out.LivroRepository;
import com.example.catalogo.domain.Autor;
import com.example.catalogo.domain.Livro;

import java.util.Objects;

public class CadastrarLivroService implements CadastrarLivroUseCase {
    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;
    private final EmailService emailService;
    private final String destinatarioEmail;

    public CadastrarLivroService(LivroRepository livroRepository, AutorRepository autorRepository, 
                                EmailService emailService, String destinatarioEmail) {
        this.livroRepository = Objects.requireNonNull(livroRepository);
        this.autorRepository = Objects.requireNonNull(autorRepository);
        this.emailService = Objects.requireNonNull(emailService);
        this.destinatarioEmail = Objects.requireNonNull(destinatarioEmail);
    }

    @Override
    public Livro cadastrar(Livro livro) {
        Autor autor = livro.getAutor();
        Autor persistedAutor = autorRepository.findByNome(autor.getNome())
                .orElseGet(() -> autorRepository.save(new Autor(autor.getNome())));
        livro.setAutor(persistedAutor);
        
        Livro livroSalvo = livroRepository.save(livro);
        
        try {
            emailService.enviarNotificacaoLivroCriado(livroSalvo, destinatarioEmail);
        } catch (Exception e) {
            System.err.println("Aviso: Falha ao enviar email de notificação - " + e.getMessage());
        }
        
        return livroSalvo;
    }
}
