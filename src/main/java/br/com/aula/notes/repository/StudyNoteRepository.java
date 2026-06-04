package br.com.aula.notes.repository;

import br.com.aula.notes.entity.StudyNoteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

// Estendemos JpaRepository passando a Entidade e o tipo do ID (Long)
public interface StudyNoteRepository extends JpaRepository<StudyNoteEntity, Long> {

    // 1. Busca notas que contenham parte da matéria (ignorando maiúsculas/minúsculas)
    List<StudyNoteEntity> findBySubjectContainingIgnoreCase(String subject);

    // 2. Busca notas que contenham parte do título (ignorando maiúsculas/minúsculas)
    List<StudyNoteEntity> findByTitleContainingIgnoreCase(String title);

    // 3. Busca apenas as notas marcadas como concluídas (completed = true)
    List<StudyNoteEntity> findByCompletedTrue();

    // 4. Busca notas por prioridade exata (LOW, MEDIUM, HIGH) ignorando maiúsculas/minúsculas
    List<StudyNoteEntity> findByPriorityIgnoreCase(String priority);
}