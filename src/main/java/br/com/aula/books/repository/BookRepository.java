package br.com.aula.books.repository;

import br.com.aula.books.entity.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

// Ao estender JpaRepository, ganhamos de graça: save(), findById(), deleteById(), etc. [cite: 182, 211]
public interface BookRepository extends JpaRepository<BookEntity, Long> {

    // O Spring lê esse nome e gera automaticamente: SELECT * FROM livros WHERE external_id = ? [cite: 228]
    Optional<BookEntity> findByExternalId(String externalId);

    // "ContatiningIgnoreCase" faz uma busca com "LIKE %termo%" ignorando maiúsculas/minúsculas [cite: 266]
    List<BookEntity> findByTitleContainingIgnoreCase(String title);

    List<BookEntity> findByAuthorsContainingIgnoreCase(String author);

    // Busca apenas os livros onde o campo favorite for igual a "true" [cite: 412]
    List<BookEntity> findByFavoriteTrue();
}