package com.example.catalogo.domain;

import java.util.Objects;

public class Livro {
    private Long id;
    private String titulo;
    private Autor autor; // agregado opcional
    private int anoPublicacao;

    public Livro(Long id, String titulo, Autor autor, int anoPublicacao) {
        this.id = id;
        this.titulo = Objects.requireNonNull(titulo, "titulo");
        this.autor = Objects.requireNonNull(autor, "autor");
        this.anoPublicacao = anoPublicacao;
    }

    public Livro(String titulo, Autor autor, int anoPublicacao) {
        this(null, titulo, autor, anoPublicacao);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public Autor getAutor() { return autor; }
    public void setAutor(Autor autor) { this.autor = autor; }
    public int getAnoPublicacao() { return anoPublicacao; }
    public void setAnoPublicacao(int anoPublicacao) { this.anoPublicacao = anoPublicacao; }

    @Override
    public String toString() {
        return "Livro{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", autor=" + (autor != null ? autor.getNome() : null) +
                ", anoPublicacao=" + anoPublicacao +
                '}';
    }
}
