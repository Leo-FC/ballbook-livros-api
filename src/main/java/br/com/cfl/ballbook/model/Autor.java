package br.com.cfl.ballbook.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "autor")
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private Integer dataNasc;
    private Integer dataMorte;

    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Livro> livros = new ArrayList<>();

    public Autor(){}

    public Autor(DadosAutor dadosAutor){
        this.nome = dadosAutor.nome();
        this.dataNasc = dadosAutor.dataNasc();
        this.dataMorte = dadosAutor.dataMorte();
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

    public Integer getDataNasc() {
        return dataNasc;
    }

    public void setDataNasc(Integer dataNasc) {
        this.dataNasc = dataNasc;
    }

    public Integer getDataMorte() {
        return dataMorte;
    }

    public void setDataMorte(Integer dataMorte) {
        this.dataMorte = dataMorte;
    }

    public List<Livro> getLivros() {
        return livros;
    }

    public void setLivros(List<Livro> livros) {
        this.livros = livros;
    }

    @Override
    public String toString() {
        String titulosLivros = livros.stream()
                .map(Livro::getTitulo)
                .collect(Collectors.joining(" ○ "));

        return "\n► Autor: " + nome +
                "\n► Ano de Nascimento: " + dataNasc +
                "\n► Ano de Falecimento: " + dataMorte +
                "\n► Livros: " + titulosLivros;
    }
}
