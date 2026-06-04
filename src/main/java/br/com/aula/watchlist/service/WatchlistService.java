package br.com.aula.watchlist.service;

import br.com.aula.watchlist.entity.WatchlistEntity;
import br.com.aula.watchlist.repository.WatchlistRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service // Avisa ao Spring: "Esta é a classe inteligente que contém as regras de negócio"
public class WatchlistService {

    // O Service precisa do Repositório para mandar salvar as coisas
    private final WatchlistRepository repository;

    // Construtor para o Spring injetar o Repositório automaticamente
    public WatchlistService(WatchlistRepository repository) {
        this.repository = repository;
    }

    /**
     * REGRA 1: Adicionar nova obra na lista
     */
    public WatchlistEntity adicionarObra(WatchlistEntity novaObra) {
        // Validação de segurança básica: não deixa salvar sem título
        if (novaObra.getTitulo() == null || novaObra.getTitulo().trim().isEmpty()) {
            throw new RuntimeException("Regra Violada: O título da obra não pode ser vazio!");
        }

        // Garante que toda obra nova comece como "não lida" por padrão
        novaObra.setFinalizado(false);

        // Manda o repositório salvar permanentemente
        return repository.save(novaObra);
    }

    /**
     * REGRA 2: Listar tudo que está salvo
     */
    public List<WatchlistEntity> listarTodos() {
        return repository.findAll();
    }

    /**
     * REGRA 3: Marcar uma obra como finalizada
     */
    public WatchlistEntity concluirObra(Long id) {
        // 1. Pede pro Repositório buscar a obra pelo ID
        WatchlistEntity obraExistente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Obra com ID " + id + " não foi encontrada!"));

        // 2. Muda o status dela para concluída
        obraExistente.setFinalizado(true);

        // 3. Salva a alteração no banco e devolve a obra atualizada
        return repository.save(obraExistente);


    }
}
