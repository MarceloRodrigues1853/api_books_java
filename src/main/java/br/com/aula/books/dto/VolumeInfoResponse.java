package br.com.aula.books.dto;

import lombok.Data;
import java.util.List;

@Data
public class VolumeInfoResponse {
    private String title;

    // Como a API externa retorna os autores em um array de textos, usamos List<String>
    private List<String> authors;

    private String publisher;
    private String publishedDate;
    private String description;
    private int pageCount;
    private String language;
}
