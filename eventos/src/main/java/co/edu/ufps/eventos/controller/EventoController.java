public package main.java.co.edu.ufps.eventos.controller;


import main.java.co.edu.ufps.eventos.model.Evento;
import main.java.co.edu.ufps.eventos.repository.EventoRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@RequestMapping("/eventos")
public class EventoController {


    private final EventoRepository repository;


    public EventoController(EventoRepository repository) {
        this.repository = repository;
    }


    // GET /eventos -> 200
    @GetMapping
    public List<Evento> listar() {
        return repository.findAll();
    }


    // GET /eventos/{id} -> 200 o 404
    @GetMapping("/{id}")
    public ResponseEntity<Evento> obtener(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    // POST /eventos -> 201 o 400
    @PostMapping
    public ResponseEntity<Evento> crear(@Valid @RequestBody Evento evento) {
        evento.setId(null);
        Evento guardado = repository.save(evento);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }
} {
    
}
