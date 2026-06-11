package biblioteca.salas.duoc.biblioteca.salas.duoc.service;

import biblioteca.salas.duoc.biblioteca.salas.duoc.model.TipoSala;
import biblioteca.salas.duoc.biblioteca.salas.duoc.repository.TipoSalaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TipoSalaService {

    @Autowired
    private TipoSalaRepository tipoSalaRepository;

    public List<TipoSala> findAll() {
        return tipoSalaRepository.findAll();
    }

    public Optional<TipoSala> findById(Integer id) {
        return tipoSalaRepository.findById(id);
    }

    public TipoSala save(TipoSala tipoSala) {
        return tipoSalaRepository.save(tipoSala);
    }

    public void delete(Integer id) {
        tipoSalaRepository.deleteById(id);
    }
}