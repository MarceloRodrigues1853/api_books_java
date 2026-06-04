package br.com.aula.notes.dto;

import lombok.Data;

@Data
public class UpdateStudyNoteRequest {
    private String title;
    private String content;
    private String subject;
    private String priority;
    private boolean completed; // Permite mudar para true ou false
}