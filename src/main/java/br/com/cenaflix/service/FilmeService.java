package br.com.cenaflix.service;

import br.com.cenaflix.dao.FilmeDAO;
import br.com.cenaflix.model.Filme;

import java.util.List;

public class FilmeService {

    private final FilmeDAO filmeDAO;

    public FilmeService() {
        this.filmeDAO = new FilmeDAO();
    }

    public void cadastrar(Filme filme) {

        if (filme == null) {
            throw new IllegalArgumentException("Filme não pode ser nulo");
        }

        if (filme.getTitulo() == null || filme.getTitulo().isBlank()) {
            throw new IllegalArgumentException("Título do filme é obrigatório");
        }

        if (filme.getAno() < 1900) {
            throw new IllegalArgumentException("Ano do filme inválido");
        }

        if (filme.getCategoria() == null) {
            throw new IllegalArgumentException("Categoria é obrigatória");
        }

        filmeDAO.salvar(filme);
    }

    public List<Filme> listar() {
        return filmeDAO.listar();
    }

    public void atualizar(Filme filme) {

        if (filme.getId() <= 0) {
            throw new IllegalArgumentException("ID inválido para atualização");
        }

        filmeDAO.atualizar(filme);
    }

    public void excluir(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido para exclusão");
        }

        filmeDAO.excluir(id);
    }
}
