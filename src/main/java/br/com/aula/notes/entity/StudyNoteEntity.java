package br.com.aula.notes.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity  // Transforma a classe em uma tabela física no banco H2
@Table(name = " anotacoes_estudo")
@Getter
@Setter
@NoArgsConstructor
public class StudyNoteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Gera IDs sequenciais automáticos (1, 2, 3...)
    private Long id;

    // Regra do slide 43: título não pode ser vazio
    private String title;

    // Regra do slide 43: conteúdo não pode ser vazio
    private String content;

    private String subject; // Matéria/Assunto do estudo

    // Regra do slide 43: deve ser LOW, MEDIUM ou HIGH
    private String priority;

    // Regra do slide 43: deve iniciar como false
    private boolean completed = false;

    // Regra do slide 43: preenchido na criação
    private LocalDateTime createdAt;

    // Regra do slide 43: atualizado no PUT e PATCH
    private LocalDateTime updatedAt;
}
