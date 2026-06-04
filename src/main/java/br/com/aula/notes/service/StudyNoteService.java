package br.com.aula.notes.service;

import br.com.aula.notes.dto.CreateStudyNoteRequest;
import br.com.aula.notes.dto.UpdateStudyNoteRequest;
import br.com.aula.notes.entity.StudyNoteEntity;
import br.com.aula.notes.repository.StudyNoteRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service // Avisa ao Spring que esta é a camada de regras de negócio e estoque das notas
public class StudyNoteService {

    private final StudyNoteRepository noteRepository;

    // Construtor para injeção do repositório
    public StudyNoteService(StudyNoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    /**
     * MÉTODO: Criar uma nova anotação (POST)
     */
    public StudyNoteEntity criarNota(CreateStudyNoteRequest request) {
        // Validações obrigatórias do slide 43
        validarCampos(request.getTitle(), request.getContent(), request.getPriority());

        StudyNoteEntity novaNota = new StudyNoteEntity();
        novaNota.setTitle(request.getTitle());
        novaNota.setContent(request.getContent());
        novaNota.setSubject(request.getSubject());
        novaNota.setPriority(request.getPriority().toUpperCase()); // Força maiúsculo

        novaNota.setCompleted(false); // Regra: inicia sempre como false
        novaNota.setCreatedAt(LocalDateTime.now()); // Regra: preenchido na criação
        novaNota.setUpdatedAt(LocalDateTime.now());

        return noteRepository.save(novaNota); // Salva no banco H2
    }

    /**
     * MÉTODO: Listar todas as notas (GET)
     */
    public List<StudyNoteEntity> listarTodas() {
        return noteRepository.findAll();
    }

    /**
     * MÉTODO: Buscar nota por ID interno
     */
    public StudyNoteEntity buscarPorId(Long id) {
        return noteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Anotação com ID " + id + " não encontrada."));
    }

    /**
     * MÉTODO: Buscar por Matéria
     */
    public List<StudyNoteEntity> buscarPorMateria(String materia) {
        return noteRepository.findBySubjectContainingIgnoreCase(materia);
    }

    /**
     * MÉTODO: Buscar por Título
     */
    public List<StudyNoteEntity> buscarPorTitulo(String titulo) {
        return noteRepository.findByTitleContainingIgnoreCase(titulo);
    }

    /**
     * MÉTODO: Atualizar anotação completa (PUT)
     */
    public StudyNoteEntity atualizarNota(Long id, UpdateStudyNoteRequest request) {
        // Busca a nota existente na prateleira
        StudyNoteEntity notaExistente = buscarPorId(id);

        // Valida as novas informações passadas
        validarCampos(request.getTitle(), request.getContent(), request.getPriority());

        // Atualiza os campos
        notaExistente.setTitle(request.getTitle());
        notaExistente.setContent(request.getContent());
        notaExistente.setSubject(request.getSubject());
        notaExistente.setPriority(request.getPriority().toUpperCase());
        notaExistente.setCompleted(request.isCompleted());

        notaExistente.setUpdatedAt(LocalDateTime.now()); // Regra: muda a data de modificação

        return noteRepository.save(notaExistente); // Salva a atualização
    }

    /**
     * MÉTODO: Marcar nota como concluída (PATCH)
     */
    public StudyNoteEntity marcarComoConcluida(Long id, boolean status) {
        StudyNoteEntity nota = buscarPorId(id);
        nota.setCompleted(status);
        nota.setUpdatedAt(LocalDateTime.now()); // Regra: muda a data de modificação
        return noteRepository.save(nota);
    }

    /**
     * MÉTODO: Deletar anotação (DELETE)
     */
    public void deletarNota(Long id) {
        StudyNoteEntity nota = buscarPorId(id);
        noteRepository.delete(nota);
    }

    /**
     * MÉTODO EXTRA: Lógica do Desafio da página 44 (Resumo Estatístico)
     */
    public java.util.Map<String, Object> gerarResumo() {
        List<StudyNoteEntity> todas = noteRepository.findAll();

        long concluidas = todas.stream().filter(StudyNoteEntity::isCompleted).count();
        long pendentes = todas.size() - concluidas;
        long altaPrioridade = todas.stream().filter(n -> "HIGH".equalsIgnoreCase(n.getPriority())).count();

        java.util.Map<String, Object> resumo = new java.util.HashMap<>();
        resumo.put("totalNotes", todas.size());
        resumo.put("completedNotes", concluidas);
        resumo.put("pendingNotes", pendentes);
        resumo.put("highPriorityNotes", altaPrioridade);

        return resumo;
    }

    /**
     * Método auxiliar privado para centralizar as validações do slide 43
     */
    private void validarCampos(String titulo, String conteudo, String prioridade) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new RuntimeException("Regra Violada: O título não pode ser vazio!");
        }
        if (conteudo == null || conteudo.trim().isEmpty()) {
            throw new RuntimeException("Regra Violada: O conteúdo não pode ser vazio!");
        }
        if (prioridade == null || (!prioridade.equalsIgnoreCase("LOW")
                && !prioridade.equalsIgnoreCase("MEDIUM")
                && !prioridade.equalsIgnoreCase("HIGH"))) {
            throw new RuntimeException("Regra Violada: A prioridade deve ser LOW, MEDIUM ou HIGH!");
        }
    }
}