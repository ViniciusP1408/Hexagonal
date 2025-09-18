package com.example.catalogo.adapters.out.jdbc;

import com.example.catalogo.application.ports.out.AutorRepository;
import com.example.catalogo.domain.Autor;

import java.sql.*;
import java.util.Optional;

public class JdbcAutorRepository implements AutorRepository {
    private final ConnectionFactory connectionFactory;

    public JdbcAutorRepository(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    @Override
    public Autor save(Autor autor) {
        if (autor.getId() == null) {
            String sql = "INSERT INTO autores (nome) VALUES (?)";
            try (Connection conn = connectionFactory.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, autor.getNome());
                ps.executeUpdate();
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        autor.setId(rs.getLong(1));
                    }
                }
                return autor;
            } catch (SQLException e) {
                throw new RuntimeException("Erro ao salvar autor", e);
            }
        } else {
            String sql = "UPDATE autores SET nome=? WHERE id=?";
            try (Connection conn = connectionFactory.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, autor.getNome());
                ps.setLong(2, autor.getId());
                ps.executeUpdate();
                return autor;
            } catch (SQLException e) {
                throw new RuntimeException("Erro ao atualizar autor", e);
            }
        }
    }

    @Override
    public Optional<Autor> findByNome(String nome) {
        String sql = "SELECT id, nome FROM autores WHERE nome = ?";
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nome);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Autor(rs.getLong("id"), rs.getString("nome")));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar autor por nome", e);
        }
    }

    @Override
    public Optional<Autor> findById(Long id) {
        String sql = "SELECT id, nome FROM autores WHERE id = ?";
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Autor(rs.getLong("id"), rs.getString("nome")));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar autor por id", e);
        }
    }
}
