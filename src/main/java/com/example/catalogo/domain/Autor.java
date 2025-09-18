package com.example.catalogo.domain;

import java.util.Objects;

public class Autor {
    private Long id;
    private String nome;

    public Autor(Long id, String nome) {
        this.id = id;
        this.nome = Objects.requireNonNull(nome, "nome");
    }

    public Autor(String nome) {
        this(null, nome);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Autor{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                '}';
    }
}
