package com.example.catalogo.adapters.in.console;

import com.example.catalogo.application.ports.in.BuscarLivroPorIdUseCase;
import com.example.catalogo.application.ports.in.CadastrarLivroUseCase;
import com.example.catalogo.application.ports.in.ListarLivrosUseCase;
import com.example.catalogo.domain.Autor;
import com.example.catalogo.domain.Livro;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class ConsoleController {
    private final CadastrarLivroUseCase cadastrarLivro;
    private final BuscarLivroPorIdUseCase buscarLivroPorId;
    private final ListarLivrosUseCase listarLivros;

    public ConsoleController(CadastrarLivroUseCase cadastrarLivro, BuscarLivroPorIdUseCase buscarLivroPorId, ListarLivrosUseCase listarLivros) {
        this.cadastrarLivro = cadastrarLivro;
        this.buscarLivroPorId = buscarLivroPorId;
        this.listarLivros = listarLivros;
    }

    public void startLoop() {
        System.out.println("API Console - Rotas simuladas:");
        System.out.println("POST /livros  | GET /livros/{id}  | GET /livros");
        System.out.println("Digite comandos no formato REST simplificado. Exemplos:");
        System.out.println("POST /livros titulo=Duna&autor=Frank Herbert&ano=1965");
        System.out.println("GET /livros");
        System.out.println("GET /livros/1");
        System.out.println("Digite 'sair' para encerrar.\n");

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("> ");
            String line = scanner.nextLine();
            if (line == null) continue;
            line = line.trim();
            if (line.equalsIgnoreCase("sair")) break;
            if (line.isEmpty()) continue;
            try {
                handle(line);
            } catch (Exception ex) {
                System.out.println("Erro: " + ex.getMessage());
            }
        }
        System.out.println("Encerrado.");
    }

    private void handle(String line) {
        if (line.startsWith("POST /livros")) {
            String[] parts = line.split(" ", 3);
            if (parts.length < 3) {
                System.out.println("Corpo esperado: titulo=...&autor=...&ano=...");
                return;
            }
            String body = parts[2];
            String titulo = extractParam(body, "titulo");
            String autorNome = extractParam(body, "autor");
            String anoStr = extractParam(body, "ano");
            int ano = Integer.parseInt(anoStr);
            Livro salvo = cadastrarLivro.cadastrar(new Livro(titulo, new Autor(autorNome), ano));
            System.out.println("201 Created: " + salvo);
            return;
        }
        if (line.equals("GET /livros")) {
            List<Livro> todos = listarLivros.listarTodos();
            if (todos.isEmpty()) {
                System.out.println("204 No Content");
            } else {
                todos.forEach(l -> System.out.println("200 OK: " + l));
            }
            return;
        }
        if (line.startsWith("GET /livros/")) {
            String idStr = line.substring("GET /livros/".length());
            Long id = Long.parseLong(idStr);
            Optional<Livro> livro = buscarLivroPorId.buscarPorId(id);
            System.out.println(livro.map(l -> "200 OK: " + l).orElse("404 Not Found"));
            return;
        }
        System.out.println("Comando não reconhecido.");
    }

    private static String extractParam(String body, String key) {
        for (String pair : body.split("&")) {
            String[] kv = pair.split("=", 2);
            if (kv.length == 2 && kv[0].equalsIgnoreCase(key)) {
                return kv[1];
            }
        }
        throw new IllegalArgumentException("Parâmetro obrigatório ausente: " + key);
    }
}
