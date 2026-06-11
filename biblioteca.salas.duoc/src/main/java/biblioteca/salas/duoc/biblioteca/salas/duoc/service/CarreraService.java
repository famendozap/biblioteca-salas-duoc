package biblioteca.salas.duoc.biblioteca.salas.duoc.service;
import biblioteca.salas.duoc.biblioteca.salas.duoc.repository.CarreraRepository;
import biblioteca.salas.duoc.biblioteca.salas.duoc.model.Carrera;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service

public class CarreraService {
    @Autowired
    private CarreraRepository carreraRepository;

    public List<Carrera> getAllCarreras() {
        return carreraRepository.findAll();
    }
    
    public Optional<Carrera> findByCodigo(String codigo) {
        return carreraRepository.findById(codigo);
    }

    public Carrera save(Carrera carrera) {
        return carreraRepository.save(carrera);
    }

    public void delete(String codigo) {
        carreraRepository.deleteById(codigo);
    }

    public List<Carrera> findAll() {
        return carreraRepository.findAll();
    }


}
