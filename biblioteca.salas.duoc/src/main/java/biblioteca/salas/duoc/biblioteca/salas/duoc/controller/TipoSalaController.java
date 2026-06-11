package biblioteca.salas.duoc.biblioteca.salas.duoc.controller;

import biblioteca.salas.duoc.biblioteca.salas.duoc.model.TipoSala;
import biblioteca.salas.duoc.biblioteca.salas.duoc.service.TipoSalaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/tiposala")
public class TipoSalaController {

    @Autowired
    private TipoSalaService tipoSalaService;

    @GetMapping
    public List<TipoSala> getAll() {
        return tipoSalaService.findAll();
    }

    @GetMapping("/{id}")
    public TipoSala getById(@PathVariable Integer id) {
        return tipoSalaService.findById(id).orElse(null);
    }

    @PostMapping
    public TipoSala create(@RequestBody TipoSala tipoSala) {
        return tipoSalaService.save(tipoSala);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        tipoSalaService.delete(id);
    }
}