package com.example.catalogo;

import com.example.catalogo.adapters.in.console.ConsoleController;
import com.example.catalogo.adapters.out.jdbc.*;
import com.example.catalogo.application.services.BuscarLivroPorIdService;
import com.example.catalogo.application.services.CadastrarLivroService;
import com.example.catalogo.application.services.ListarLivrosService;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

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

        var cadastrar = new CadastrarLivroService(livroRepo, autorRepo);
        var buscarPorId = new BuscarLivroPorIdService(livroRepo);
        var listar = new ListarLivrosService(livroRepo);

        ConsoleController controller = new ConsoleController(cadastrar, buscarPorId, listar);
        controller.startLoop();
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
