package biblioteca.salas.duoc.biblioteca.salas.duoc.controller;

import biblioteca.salas.duoc.biblioteca.salas.duoc.model.Sala;
import biblioteca.salas.duoc.biblioteca.salas.duoc.service.SalaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/salas")
public class SalaController {

    @Autowired
    private SalaService salaService;

    @GetMapping
    public List<Sala> getAll() {
        return salaService.findAll();
    }

    @GetMapping("/{id}")
    public Sala getById(@PathVariable Integer id) {
        return salaService.findById(id).orElse(null);
    }

    @PostMapping
    public Sala create(@RequestBody Sala sala) {
        return salaService.save(sala);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        salaService.delete(id);
    }
}