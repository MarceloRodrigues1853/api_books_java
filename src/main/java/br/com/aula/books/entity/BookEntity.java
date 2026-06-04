package br.com.aula.books.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity // Avisa ao JPA que esta classe representa uma tabela no banco [cite: 124]
@Table(name = "livros") // Opcional: define um nome customizado para a tabela [cite: 328]
@Getter // Cria os métodos de leitura automaticamente [cite: 141]
@Setter // Cria os métodos de escrita automaticamente [cite: 141]
@NoArgsConstructor // O JPA OBRIGA a ter um construtor vazio/padrão [cite: 99]
public class BookEntity {

    @Id // Marca este campo como a Chave Primária da tabela [cite: 125]
    @GeneratedValue(strategy = GenerationType.IDENTITY) // O banco gerencia o auto-incremento (1, 2, 3...) [cite: 171]
    private Long id;

    // Guardará o ID que vem lá da API externa para evitarmos duplicidade [cite: 379, 388]
    private String externalId;

    private String title;

    // Como autores e editoras podem vir como listas ou textos longos, usamos String simples
    private String authors;
    private String publisher;
    private String publishedDate;

    // Usamos para textos muito longos na descrição
    private String description;

    private int pageCount;
    private String language;

    // Campo booleano para controlar se o livro foi favoritado [cite: 395]
    private boolean favorite;

    // Registra o momento exato em que o registro entrou no banco [cite: 396]
    private LocalDateTime importedAt;
}