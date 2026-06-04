package br.com.aula.books.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class BookItemResponse {

    // Captura a chave única do livro (ex: "/works/OL123W")
    @JsonProperty("key")
    private String id;

    // O título vem direto na raiz do documento na Open Library
    private String title;

    // Criamos um método para fingir que temos o volumeInfo.
    // O @JsonIgnore impede que o Jackson tente mapear isso no JSON e estoure o erro!
    @com.fasterxml.jackson.annotation.JsonIgnore
    public VolumeInfoResponse getVolumeInfo() {
        VolumeInfoResponse info = new VolumeInfoResponse();
        info.setTitle(this.title);
        info.setAuthors(this.authors);
        info.setPublisher((this.publishers != null && !this.publishers.isEmpty()) ? this.publishers.get(0) : "Desconhecido");
        info.setPublishedDate((this.publishDates != null && !this.publishDates.isEmpty()) ? this.publishDates.get(0) : "N/A");
        info.setDescription("Importado via Open Library API");
        info.setPageCount(0);
        info.setLanguage("pt");
        return info;
    }

    // Campos reais que o Jackson vai mapear do JSON da internet
    @JsonProperty("author_name")
    private List<String> authors;

    @JsonProperty("publisher")
    private List<String> publishers;

    @JsonProperty("publish_date")
    private List<String> publishDates;
}