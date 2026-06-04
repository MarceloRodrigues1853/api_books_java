package br.com.aula.notes.dto;

import lombok.Data;

@Data // Aqui podemos usar o @Data tranquilamente pois é um DTO de entrada
public class CreateStudyNoteRequest {
    private String title;
    private String content;
    private String subject;
    private String priority; // Lembrar de digitar LOW, MEDIUM ou HIGH no Postman
}