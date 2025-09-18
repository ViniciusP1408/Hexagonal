package com.example.catalogo.application.ports.out;

import com.example.catalogo.domain.Livro;

public interface EmailService {
    void enviarNotificacaoLivroCriado(Livro livro, String destinatario);
}
