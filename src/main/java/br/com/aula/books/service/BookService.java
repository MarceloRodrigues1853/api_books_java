package br.com.aula.books.service;

import br.com.aula.books.dto.BookItemResponse;
import br.com.aula.books.dto.GoogleBooksResponse;
import br.com.aula.books.entity.BookEntity;
import br.com.aula.books.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final RestTemplate restTemplate;

    public BookService(BookRepository bookRepository, RestTemplate restTemplate) {
        this.bookRepository = bookRepository;
        this.restTemplate = restTemplate;
    }

    /**
     * REGRA 1 ALTERADA: Consumindo a Open Library para fugir do erro 429!
     */
    public void importarLivros(String termo) {
        // MUDANÇA AQUI: Nova URL da Open Library indicada no Slide 28
        String url = "https://openlibrary.org/search.json?q=" + termo;

        // O RestTemplate dispara o GET e o Jackson faz a conversão usando os nossos @JsonProperty
        GoogleBooksResponse respostaApi = restTemplate.getForObject(url, GoogleBooksResponse.class);

        if (respostaApi == null || respostaApi.getItems() == null || respostaApi.getItems().isEmpty()) {
            return;
        }

        // Limita a no máximo 5 livros salvos no H2
        List<BookItemResponse> itensParaImportar = respostaApi.getItems().stream()
                .limit(5)
                .collect(Collectors.toList());

        for (BookItemResponse item : itensParaImportar) {
            // Evita duplicidade por ID externo
            if (bookRepository.findByExternalId(item.getId()).isPresent()) {
                continue;
            }

            BookEntity novaEntidade = new BookEntity();
            novaEntidade.setExternalId(item.getId());

            if (item.getVolumeInfo() != null) {
                var info = item.getVolumeInfo();
                novaEntidade.setTitle(info.getTitle());
                novaEntidade.setPublisher(info.getPublisher());
                novaEntidade.setPublishedDate(info.getPublishedDate());
                novaEntidade.setDescription(info.getDescription());
                novaEntidade.setPageCount(info.getPageCount());
                novaEntidade.setLanguage(info.getLanguage());

                // O seu raciocínio com Streams juntando a lista de autores em uma String:
                if (info.getAuthors() != null && !info.getAuthors().isEmpty()) {
                    String autoresConcatenados = info.getAuthors().stream()
                            .collect(Collectors.joining(", "));
                    novaEntidade.setAuthors(autoresConcatenados);
                }
            }

            novaEntidade.setFavorite(false);
            novaEntidade.setImportedAt(LocalDateTime.now());

            bookRepository.save(novaEntidade);
        }
    }

    /**
     * REGRA 2: Listar todos os livros do banco
     */
    public List<BookEntity> listarTodos() {
        return bookRepository.findAll();
    }

    /**
     * REGRA 3: Buscar por ID interno do banco
     */
    public BookEntity buscarPorId(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livro com o ID " + id + " não encontrado."));
    }

    /**
     * REGRA 4: Buscar livros por parte do título
     */
    public List<BookEntity> buscarPorTitulo(String titulo) {
        return bookRepository.findByTitleContainingIgnoreCase(titulo);
    }

    /**
     * REGRA 5: Buscar livros por parte do autor (Pedido no slide 31)
     */
    public List<BookEntity> buscarPorAutor(String autor) {
        return bookRepository.findByAuthorsContainingIgnoreCase(autor);
    }

    /**
     * REGRA 6: Listar apenas os livros que foram favoritados (Pedido no slide 31)
     */
    public List<BookEntity> listarFavoritos() {
        return bookRepository.findByFavoriteTrue();
    }

    /**
     * REGRA 7: Deletar um livro do banco (Pedido no slide 31)
     */
    public void deletarLivro(Long id) {
        // Verifica se o livro existe antes de tentar deletar
        BookEntity livro = buscarPorId(id);
        bookRepository.delete(livro);
    }

    /**
     * REGRA 8: Altera o status de favorito de um livro existente
     * Reparou que não usamos ResponseEntity aqui? Só lógica pura!
     */
    public BookEntity alternarFavorito(Long id, boolean statusFavorito) {
        // 1. Pede pro almoxarife buscar o livro atual na prateleira
        BookEntity livroExistente = buscarPorId(id);

        // 2. Modifica a propriedade do objeto
        livroExistente.setFavorite(statusFavorito);

        // 3. Salva a alteração de volta no banco e retorna o livro atualizado
        return bookRepository.save(livroExistente);
    }
}