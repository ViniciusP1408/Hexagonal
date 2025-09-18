package com.example.catalogo.adapters.out.email;

import com.example.catalogo.application.ports.out.EmailService;
import com.example.catalogo.domain.Livro;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.Properties;

public class JavaMailEmailService implements EmailService {
    private final String smtpHost;
    private final String smtpPort;
    private final String username;
    private final String password;
    private final String fromEmail;

    public JavaMailEmailService(String smtpHost, String smtpPort, String username, String password, String fromEmail) {
        this.smtpHost = smtpHost;
        this.smtpPort = smtpPort;
        this.username = username;
        this.password = password;
        this.fromEmail = fromEmail;
    }

    @Override
    public void enviarNotificacaoLivroCriado(Livro livro, String destinatario) {
        try {
            Properties props = new Properties();
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");
            props.put("mail.smtp.host", smtpHost);
            props.put("mail.smtp.port", smtpPort);
            props.put("mail.smtp.ssl.protocols", "TLSv1.2");

            Session session = Session.getInstance(props, new Authenticator() {
                @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(username, password);
                }
            });

            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(fromEmail));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destinatario));
            message.setSubject("Novo Livro Cadastrado - " + livro.getTitulo());
            
            String corpo = String.format(
                "Um novo livro foi cadastrado no sistema!\n\n" +
                "Título: %s\n" +
                "Autor: %s\n" +
                "Ano: %d\n" +
                "ID: %d\n\n" +
                "Sistema de Catálogo Hexagonal",
                livro.getTitulo(),
                livro.getAutor().getNome(),
                livro.getAnoPublicacao(),
                livro.getId()
            );
            
            message.setText(corpo);

            Transport.send(message);
            System.out.println("Email enviado com sucesso para: " + destinatario);
            
        } catch (MessagingException e) {
            System.err.println("Erro ao enviar email: " + e.getMessage());
        }
    }
}
