package br.com.cenaflix.model;

public class Filme {

    private int id;
    private String titulo;
    private int ano;
    private Categoria categoria;

    public Filme() {
    }

    public Filme(String titulo, int ano, Categoria categoria) {
        this.titulo = titulo;
        this.ano = ano;
        this.categoria = categoria;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
}
