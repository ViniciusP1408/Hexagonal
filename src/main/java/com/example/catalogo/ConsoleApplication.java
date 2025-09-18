package com.example.catalogo;

import com.example.catalogo.adapters.in.console.ConsoleController;
import com.example.catalogo.adapters.out.email.JavaMailEmailService;
import com.example.catalogo.adapters.out.jdbc.*;
import com.example.catalogo.application.ports.out.EmailService;
import com.example.catalogo.application.services.BuscarLivroPorIdService;
import com.example.catalogo.application.services.CadastrarLivroService;
import com.example.catalogo.application.services.ListarLivrosService;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;
import java.util.Scanner;

public class ConsoleApplication {
    public static void main(String[] args) throws SQLException {
        Properties props = loadProperties();
        String url = props.getProperty("db.url", "jdbc:h2:./data/catalogo;AUTO_SERVER=TRUE");
        String user = props.getProperty("db.user", "capgemini");
        String pass = props.getProperty("db.password", "capgemini");

        ConnectionFactory cf = new ConnectionFactory(url, user, pass);
        try (Connection conn = cf.getConnection()) {
            SchemaInitializer.init(conn);
        }

        JdbcAutorRepository autorRepo = new JdbcAutorRepository(cf);
        JdbcLivroRepository livroRepo = new JdbcLivroRepository(cf);

        EmailService emailService = criarEmailService(props);
        
        String destinatarioEmail = solicitarEmailDestinatario();

        var cadastrar = new CadastrarLivroService(livroRepo, autorRepo, emailService, destinatarioEmail);
        var buscarPorId = new BuscarLivroPorIdService(livroRepo);
        var listar = new ListarLivrosService(livroRepo);

        ConsoleController controller = new ConsoleController(cadastrar, buscarPorId, listar);
        controller.startLoop();
    }

    private static EmailService criarEmailService(Properties props) {
        String smtpHost = props.getProperty("mail.smtp.host", "smtp.gmail.com");
        String smtpPort = props.getProperty("mail.smtp.port", "587");
        String username = props.getProperty("mail.smtp.username", "vinicius.pferreira@ufrpe.br");
        String password = props.getProperty("mail.smtp.password", "sua_senha_de_app");
        String fromEmail = props.getProperty("mail.from", "vinicius.pferreira@ufrpe.br");
        
        return new JavaMailEmailService(smtpHost, smtpPort, username, password, fromEmail);
    }
    
    @SuppressWarnings("resource") 
    private static String solicitarEmailDestinatario() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Configuração de Notificações ===");
        System.out.print("Para qual email deseja receber notificações de novos livros? ");
        String email = scanner.nextLine().trim();
        
        while (email.isEmpty() || !email.contains("@")) {
            System.out.print("Por favor, digite um email válido: ");
            email = scanner.nextLine().trim();
        }
        
        System.out.println("Email configurado: " + email);
        System.out.println("=====================================\n");
        return email;
    }

    private static Properties loadProperties() {
        Properties props = new Properties();
        try (InputStream in = ConsoleApplication.class.getClassLoader().getResourceAsStream("application.properties")) {
            if (in != null) props.load(in);
        } catch (IOException e) {
        }
        return props;
    }
}
