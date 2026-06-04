package br.com.aula.notes.controller;

import br.com.aula.notes.dto.CreateStudyNoteRequest;
import br.com.aula.notes.dto.UpdateStudyNoteRequest;
import br.com.aula.notes.entity.StudyNoteEntity;
import br.com.aula.notes.service.StudyNoteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/notes") // Rota base pedida nos slides
public class StudyNoteController {

    private final StudyNoteService noteService;

    public StudyNoteController(StudyNoteService noteService) {
        this.noteService = noteService;
    }

    // 1. CREATE - Criar anotação (POST)
    @PostMapping
    public ResponseEntity<?> criar(@RequestBody CreateStudyNoteRequest request) {
        try {
            StudyNoteEntity novaNota = noteService.criarNota(request);
            return ResponseEntity.status(201).body(novaNota); // Retorna 201 Created
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 2. READ - Listar todas (GET)
    @GetMapping
    public ResponseEntity<List<StudyNoteEntity>> listarTodas() {
        return ResponseEntity.ok(noteService.listarTodas());
    }

    // 3. READ - Buscar por assunto/matéria
    @GetMapping("/subject/{subject}")
    public ResponseEntity<List<StudyNoteEntity>> buscarPorMateria(@PathVariable("subject") String subject) {
        return ResponseEntity.ok(noteService.buscarPorMateria(subject));
    }

    // 4. READ - Buscar por título na query string (?title=...)
    // Correção automática para @GetMapping
    @GetMapping("/search")
    public ResponseEntity<List<StudyNoteEntity>> buscarPorTitulo(@RequestParam("title") String title) {
        return ResponseEntity.ok(noteService.buscarPorTitulo(title));
    }

    // 5. UPDATE - Atualizar anotação completa (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable("id") Long id, @RequestBody UpdateStudyNoteRequest request) {
        try {
            StudyNoteEntity notaAtualizada = noteService.atualizarNota(id, request);
            return ResponseEntity.ok(notaAtualizada);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 6. PATCH - Marcar como concluída
    @PatchMapping("/{id}/complete")
    public ResponseEntity<?> marcarConcluida(@PathVariable("id") Long id, @RequestParam("completed") boolean completed) {
        try {
            StudyNoteEntity nota = noteService.marcarComoConcluida(id, completed);
            return ResponseEntity.ok(nota);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 7. DELETE - Remover anotação (Retorna 204 No Content)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable("id") Long id) {
        try {
            noteService.deletarNota(id);
            return ResponseEntity.noContent().build(); // Retorna o status 204 exigido!
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 8. DESAFIO EXTRA - Resumo/Dashboard (GET /api/notes/summary)
    @GetMapping("/summary")
    public ResponseEntity<Map<String, Object>> obterResumo() {
        return ResponseEntity.ok(noteService.gerarResumo());
    }
}
