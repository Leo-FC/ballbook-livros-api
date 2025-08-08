package br.com.cfl.ballbook.repository;

import br.com.cfl.ballbook.model.Autor;
import br.com.cfl.ballbook.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface LivroRepository extends JpaRepository<Livro, Long> {
    Optional<Livro> findByTitulo(String titulo);

    List<Livro> findByIdioma(String idioma);
}
