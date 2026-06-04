package br.com.aula.books.controller;

import br.com.aula.books.entity.BookEntity;
import br.com.aula.books.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping("/import")
    public ResponseEntity<String> importar(@RequestParam("term") String termo) {
        try {
            bookService.importarLivros(termo);
            return ResponseEntity.ok("Importação concluída para o termo: " + termo);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erro ao importar: " + e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<BookEntity>> listarTodos() {
        return ResponseEntity.ok(bookService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookEntity> buscarPorId(@PathVariable("id") Long id) {
        try {
            BookEntity livro = bookService.buscarPorId(id);
            return ResponseEntity.ok(livro);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/search")
    public ResponseEntity<List<BookEntity>> buscarPorTitulo(@RequestParam("title") String titulo) {
        return ResponseEntity.ok(bookService.buscarPorTitulo(titulo));
    }

    @GetMapping("/author")
    public ResponseEntity<List<BookEntity>> buscarPorAutor(@RequestParam("name") String autor) {
        return ResponseEntity.ok(bookService.buscarPorAutor(autor));
    }

    @GetMapping("/favorites")
    public ResponseEntity<List<BookEntity>> listarFavoritos() {
        return ResponseEntity.ok(bookService.listarFavoritos());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable("id") Long id) {
        try {
            bookService.deletarLivro(id);
            return ResponseEntity.noContent().build(); // Retorna 204 No Content como manda o padrão REST
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // O ENDPOINT MISTO: Atualiza o status de favorito
    @PatchMapping("/{id}/favorite")
    public ResponseEntity<BookEntity> favoritar(
            @PathVariable("id") Long id,
            @RequestParam("favorite") boolean favoritar) {
        try {
            BookEntity livroAtualizado = bookService.alternarFavorito(id, favoritar);
            return ResponseEntity.ok(livroAtualizado);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // --- MÉTODOS EXTRAS PARA O TESTE DE SEGURANÇA DA PROFESSORA ---

    @PostMapping("/favorites")
    public ResponseEntity<String> adicionarFavoritoAdmin() {
        return ResponseEntity.ok("Acesso Permitido ADMIN: Rota POST /favorites acessada com sucesso!");
    }

    @DeleteMapping("/favorites/{id}")
    public ResponseEntity<String> removerFavoritoAdmin(@PathVariable("id") Long id) {
        return ResponseEntity.ok("Acesso Permitido ADMIN: Rota DELETE /favorites/" + id + " acessada com sucesso!");
    }
}