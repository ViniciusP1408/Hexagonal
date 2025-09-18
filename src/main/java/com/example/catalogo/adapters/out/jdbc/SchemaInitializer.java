package com.example.catalogo.adapters.out.jdbc;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class SchemaInitializer {
    public static void init(Connection connection) throws SQLException {
        try (Statement st = connection.createStatement()) {
            st.executeUpdate("CREATE TABLE IF NOT EXISTS autores (" +
                    "id IDENTITY PRIMARY KEY, " +
                    "nome VARCHAR(255) NOT NULL UNIQUE" +
                    ")");

            st.executeUpdate("CREATE TABLE IF NOT EXISTS livros (" +
                    "id IDENTITY PRIMARY KEY, " +
                    "titulo VARCHAR(255) NOT NULL, " +
                    "autor_id BIGINT NOT NULL, " +
                    "ano_publicacao INT NOT NULL, " +
                    "CONSTRAINT fk_autor FOREIGN KEY (autor_id) REFERENCES autores(id)" +
                    ")");
        }
    }
}
