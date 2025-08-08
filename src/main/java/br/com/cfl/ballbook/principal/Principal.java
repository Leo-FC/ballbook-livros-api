package br.com.cfl.ballbook.principal;

import br.com.cfl.ballbook.model.*;
import br.com.cfl.ballbook.repository.AutorRepository;
import br.com.cfl.ballbook.repository.LivroRepository;
import br.com.cfl.ballbook.service.ConsumoAPI;
import br.com.cfl.ballbook.service.ConverteDados;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Principal {

    private final String ENDERECO = "https://gutendex.com/books/?search=";

    private ConsumoAPI consumo= new ConsumoAPI();
    private ConverteDados conversor = new ConverteDados();

    private Scanner sc = new Scanner(System.in);


    private LivroRepository livroRepositorio;
    private AutorRepository autorRepositorio;
    public Principal(LivroRepository livroRepositorio, AutorRepository autorRepositorio) {
        this.livroRepositorio = livroRepositorio;
        this.autorRepositorio = autorRepositorio;
    }

    public void exibeMenu() {
        var opcao = -1;

        while(opcao != 0){
            var menu = """
                    \n
                    (1) Buscar livro pelo título.
                    (2) Listar livros registrados.
                    (3) Listar autores registrados.
                    (4) Listar autores vivos em um determinado ano.
                    (5) Listar livro em um determinado idioma.
                   
                    (0) Sair
                    """;

            System.out.println(menu);
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao){
                case 1:
                    buscarLivroPeloTitulo();
                    break;
                case 2:
                    listarLivrosRegistrados();
                    break;
                case 3:
                    listarAutoresRegistrados();
                    break;
                case 4:
                    listarAutoresVivosEmDeterminadoAno();
                    break;
                case 5:
                    listarLivroEmDeterminadoIdioma();
                    break;
                case 0:
                    break;
            }

        }
    }



    private ResultadoBusca getDadosTitulo(){
        System.out.println("Digite o nome do livro: ");
        var nomeLivro = sc.nextLine().toLowerCase().replace(" ","+");
        var json = consumo.obterDados(ENDERECO + nomeLivro);
        ResultadoBusca resultadoBusca = conversor.obterDados(json, ResultadoBusca.class);

        return resultadoBusca;
    }

    private void buscarLivroPeloTitulo(){

        ResultadoBusca busca = getDadosTitulo();

        DadosLivro dadosLivro = busca.livros().get(0);
        DadosAutor dadosAutor = busca.livros().get(0).autores().get(0);

        Livro livroEncontrado;

        Optional<Livro> livroExistente = livroRepositorio.findByTitulo(dadosLivro.titulo());
        Optional<Autor> autorExistente = autorRepositorio.findByNome(dadosAutor.nome());

        if(livroExistente.isEmpty()) {

            if (autorExistente.isPresent()) {
                Autor autor = autorExistente.get();
                livroEncontrado = new Livro(dadosLivro, autor);
                livroRepositorio.save(livroEncontrado);

            } else {
                Autor novoAutor = new Autor(dadosAutor);
                autorRepositorio.save(novoAutor);

                livroEncontrado = new Livro(dadosLivro, novoAutor);
                livroRepositorio.save(livroEncontrado);

            }
            System.out.println(livroEncontrado);

        }else {
            System.out.println("Este livro já está cadastrado no banco de dados.");
        }
    }

    private void listarLivrosRegistrados() {
        livroRepositorio.findAll()
                .forEach(System.out::println);
    }

    private void listarAutoresRegistrados() {
        autorRepositorio.findAll()
                .forEach(System.out::println);
    }

    private void listarAutoresVivosEmDeterminadoAno(){
        System.out.println("Digite o ano: ");
        var ano = sc.nextInt();
        sc.nextLine();

        autorRepositorio.procurarAutorVivoEmDeterminadoAno(ano).forEach(System.out::println);
    }

    private void listarLivroEmDeterminadoIdioma(){
        System.out.println("Digite a sigla do idioma. (Exemplos: pt, en, es, fr)");
        var idioma = sc.nextLine().toLowerCase();

        livroRepositorio.findByIdioma(idioma).forEach(System.out::println);

    }
}
