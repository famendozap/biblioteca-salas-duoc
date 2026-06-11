package biblioteca.salas.duoc.biblioteca.salas.duoc.controller;
import biblioteca.salas.duoc.biblioteca.salas.duoc.model.Carrera;
import biblioteca.salas.duoc.biblioteca.salas.duoc.service.CarreraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/carreras")

public class CarreraController {
    @Autowired
    private CarreraService carreraService;

    @GetMapping
    public List<Carrera> getAll() {
        return carreraService.findAll();
    }

    @GetMapping("/{codigo}")
    public Carrera getByCodigo(@PathVariable String codigo) {
        return carreraService.findByCodigo(codigo).orElse(null);
    }

    @PostMapping
    public Carrera create(@RequestBody Carrera carrera) {
        return carreraService.save(carrera);
    }

    @DeleteMapping("/{codigo}")
    public void delete(@PathVariable String codigo) {
        carreraService.delete(codigo);
    }

}
