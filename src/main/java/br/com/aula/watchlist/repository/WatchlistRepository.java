package br.com.aula.watchlist.repository;

import br.com.aula.watchlist.entity.WatchlistEntity;
import org.springframework.data.jpa.repository.JpaRepository;

// Estendemos o JpaRepository passando 2 coisas:
// 1. Qual é a Entidade que ele vai gerenciar (WatchlistEntity)
// 2. Qual é o tipo da Chave Primária (@Id) daquela Entidade (Long)
public interface WatchlistRepository extends JpaRepository<WatchlistEntity, Long> {

    // Como a professora ensinou, podemos criar buscas personalizadas só escrevendo o nome do método!
    // Se a gente quiser no futuro buscar só os Donghuas, o Spring monta o SQL sozinho com essa linha abaixo:
    // List<WatchlistEntity> findByTipoIgnoreCase(String tipo);
}
