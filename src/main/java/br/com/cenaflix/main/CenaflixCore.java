package br.com.cenaflix.main;

import br.com.cenaflix.model.Categoria;
import br.com.cenaflix.model.Filme;
import br.com.cenaflix.service.FilmeService;

import java.util.List;

public class CenaflixCore {

    public static void main(String[] args) {

        FilmeService filmeService = new FilmeService();

        // === TESTE 1: Cadastro ===
        Categoria categoria = new Categoria("Ação");
        categoria.setId(1); // simula categoria existente no banco

        Filme filme = new Filme("Matrix", 1999, categoria);

        try {
            filmeService.cadastrar(filme);
            System.out.println("✔ Filme cadastrado com sucesso!");
        } catch (Exception e) {
            System.out.println("❌ Erro ao cadastrar filme: " + e.getMessage());
        }

        // === TESTE 2: Listagem ===
        System.out.println("\n📃 Lista de filmes:");
        List<Filme> filmes = filmeService.listar();

        for (Filme f : filmes) {
            System.out.println(
                "ID: " + f.getId() +
                " | Título: " + f.getTitulo() +
                " | Ano: " + f.getAno()
            );
        }

        // === TESTE 3: Validação (erro esperado) ===
        try {
            Filme filmeInvalido = new Filme("", 1800, categoria);
            filmeService.cadastrar(filmeInvalido);
        } catch (Exception e) {
            System.out.println("\n✔ Validação funcionando: " + e.getMessage());
        }
    }
}
