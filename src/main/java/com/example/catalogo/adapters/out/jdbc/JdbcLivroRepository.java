package com.example.catalogo.adapters.out.jdbc;

import com.example.catalogo.application.ports.out.LivroRepository;
import com.example.catalogo.domain.Autor;
import com.example.catalogo.domain.Livro;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcLivroRepository implements LivroRepository {
    private final ConnectionFactory connectionFactory;

    public JdbcLivroRepository(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    @Override
    public Livro save(Livro livro) {
        if (livro.getId() == null) {
            String sql = "INSERT INTO livros (titulo, autor_id, ano_publicacao) VALUES (?, ?, ?)";
            try (Connection conn = connectionFactory.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, livro.getTitulo());
                ps.setLong(2, livro.getAutor().getId());
                ps.setInt(3, livro.getAnoPublicacao());
                ps.executeUpdate();
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) livro.setId(rs.getLong(1));
                }
                return livro;
            } catch (SQLException e) {
                throw new RuntimeException("Erro ao salvar livro", e);
            }
        } else {
            String sql = "UPDATE livros SET titulo=?, autor_id=?, ano_publicacao=? WHERE id=?";
            try (Connection conn = connectionFactory.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, livro.getTitulo());
                ps.setLong(2, livro.getAutor().getId());
                ps.setInt(3, livro.getAnoPublicacao());
                ps.setLong(4, livro.getId());
                ps.executeUpdate();
                return livro;
            } catch (SQLException e) {
                throw new RuntimeException("Erro ao atualizar livro", e);
            }
        }
    }

    @Override
    public Optional<Livro> findById(Long id) {
        String sql = "SELECT l.id, l.titulo, l.ano_publicacao, a.id AS autor_id, a.nome AS autor_nome " +
                "FROM livros l JOIN autores a ON l.autor_id = a.id WHERE l.id = ?";
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Autor autor = new Autor(rs.getLong("autor_id"), rs.getString("autor_nome"));
                    Livro livro = new Livro(rs.getLong("id"), rs.getString("titulo"), autor, rs.getInt("ano_publicacao"));
                    return Optional.of(livro);
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar livro por id", e);
        }
    }

    @Override
    public List<Livro> findAll() {
        String sql = "SELECT l.id, l.titulo, l.ano_publicacao, a.id AS autor_id, a.nome AS autor_nome " +
                "FROM livros l JOIN autores a ON l.autor_id = a.id ORDER BY l.id";
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<Livro> lista = new ArrayList<>();
            while (rs.next()) {
                Autor autor = new Autor(rs.getLong("autor_id"), rs.getString("autor_nome"));
                Livro livro = new Livro(rs.getLong("id"), rs.getString("titulo"), autor, rs.getInt("ano_publicacao"));
                lista.add(livro);
            }
            return lista;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar livros", e);
        }
    }
}
