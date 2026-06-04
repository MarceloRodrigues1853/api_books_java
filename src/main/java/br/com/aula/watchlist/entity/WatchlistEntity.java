package br.com.aula.watchlist.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity // 1. Avisa ao Spring: "Crie uma tabela no banco de dados baseada nesta classe"
@Data   // 2. O Lombok cria os Getters e Setters invisivelmente para não poluir o código
public class WatchlistEntity {

    @Id // 3. Avisa que este é o identificador único (a Chave Primária)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 4. O banco vai gerar os números sozinho (1, 2, 3...)
    private Long id;

    private String titulo; // Ex: "Solo Leveling"

    private String tipo; // Ex: "Manhwa" ou "Donghua"

    private boolean finalizado = false; // Todo item novo entra como não lido/assistido
}