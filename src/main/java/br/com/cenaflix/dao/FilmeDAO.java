package br.com.cenaflix.dao;

import br.com.cenaflix.model.Filme;
import br.com.cenaflix.util.ConnectionFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FilmeDAO {

    public void salvar(Filme filme) {
        String sql = "INSERT INTO filmes (titulo, ano, categoria_id) VALUES (?, ?, ?)";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, filme.getTitulo());
            stmt.setInt(2, filme.getAno());
            stmt.setInt(3, filme.getCategoria().getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar filme", e);
        }
    }

    public List<Filme> listar() {
        String sql = "SELECT * FROM filmes";
        List<Filme> filmes = new ArrayList<>();

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Filme filme = new Filme();
                filme.setId(rs.getInt("id"));
                filme.setTitulo(rs.getString("titulo"));
                filme.setAno(rs.getInt("ano"));
                filmes.add(filme);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar filmes", e);
        }

        return filmes;
    }

    public void atualizar(Filme filme) {
        String sql = "UPDATE filmes SET titulo = ?, ano = ? WHERE id = ?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, filme.getTitulo());
            stmt.setInt(2, filme.getAno());
            stmt.setInt(3, filme.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar filme", e);
        }
    }

    public void excluir(int id) {
        String sql = "DELETE FROM filmes WHERE id = ?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao excluir filme", e);
        }
    }
}
