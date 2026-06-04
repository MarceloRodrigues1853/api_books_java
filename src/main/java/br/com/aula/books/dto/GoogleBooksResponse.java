package br.com.aula.books.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.util.List;

@Data
public class GoogleBooksResponse {
    // Mapeia o array "docs" que vem na raiz da Open Library para a nossa lista
    @JsonProperty("docs")
    private List<BookItemResponse> items;
}