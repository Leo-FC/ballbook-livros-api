package br.com.cfl.ballbook.repository;

import br.com.cfl.ballbook.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface AutorRepository extends JpaRepository<Autor, Long> {
    Optional<Autor> findByNome(String nome);

    @Query("SELECT a from Autor a WHERE a.dataNasc <= :ano AND a.dataMorte >= :ano")
    List<Autor> procurarAutorVivoEmDeterminadoAno(Integer ano);
}
