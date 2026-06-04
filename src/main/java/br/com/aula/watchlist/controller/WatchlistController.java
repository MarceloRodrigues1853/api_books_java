package br.com.aula.watchlist.controller;

import br.com.aula.watchlist.entity.WatchlistEntity;
import br.com.aula.watchlist.service.WatchlistService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Avisa ao Spring que este é o balcão de atendimento web
@RequestMapping("/api/watchlist") // A URL principal da nossa loja
public class WatchlistController {

    private final WatchlistService service;

    // Construtor para colocar o Service para trabalhar aqui no balcão
    public WatchlistController(WatchlistService service) {
        this.service = service;
    }

    // 1. ENDPOINT PARA ADICIONAR (POST)
    @PostMapping
    public ResponseEntity<?> adicionar(@RequestBody WatchlistEntity novaObra) {
        try{
            WatchlistEntity salva = service.adicionarObra(novaObra);
            return ResponseEntity.status(201).body(salva); // Devolve 201 Created!
        } catch(Exception e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 2. ENDPOINT PARA LISTAR TUDO (GET)
    @GetMapping
    public ResponseEntity<List<WatchlistEntity>> listar() {
        return ResponseEntity.ok(service.listarTodos());
    }

    // 3. ENDPOINT PARA MARCAR COMO FINALIZADO (PATCH)
    @PatchMapping("/{id}/concluir")
    public ResponseEntity<?> concluir(@PathVariable("id") Long id) {
        try {
            WatchlistEntity concluida = service.concluirObra(id);
            return ResponseEntity.ok(concluida);
        } catch(Exception e){
            return ResponseEntity.notFound().build();
        }
    }
}
