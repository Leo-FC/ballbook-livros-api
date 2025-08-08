package br.com.cfl.ballbook.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "livros")
public class Livro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String idioma;
    private Integer qtdDownloads;

    @ManyToOne
    private Autor autor;

    public Livro(){}

    public Livro(DadosLivro dadosLivro, Autor autor){
        this.autor = autor;
        this.titulo = dadosLivro.titulo();
        this.idioma = dadosLivro.idiomas().get(0);
        this.qtdDownloads = dadosLivro.qtdDownloads();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public Integer getQtdDownloads() {
        return qtdDownloads;
    }

    public void setQtdDownloads(Integer qtdDownloads) {
        this.qtdDownloads = qtdDownloads;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    @Override
    public String toString() {
        return "\n••••••••••••••••••••••••••••••" +
                "\n► Dados do Livro" +
                "\n• Titulo: " + titulo +
                "\n• Autor: " + autor.getNome() +
                "\n• Idioma: " + idioma +
                "\n• Número de Downloads: " + qtdDownloads +
                "\n••••••••••••••••••••••••••••••";
    }
}
