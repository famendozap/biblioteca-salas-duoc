package biblioteca.salas.duoc.biblioteca.salas.duoc.repository;

import biblioteca.salas.duoc.biblioteca.salas.duoc.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Date;
import java.util.List;
import java.time.LocalDate;

public interface ReservaRepository extends JpaRepository<Reserva, Integer> {
    List<Reserva> findBySalaCodigo(Integer codigoSala);
    
    List<Reserva> findByFechaSolicitada(LocalDate fecha);
    List<Reserva> findByEstado(Integer estado);
    List<Reserva> findByFechaSolicitadaBetween(LocalDate start, LocalDate end);
    long countByEstudianteId(Integer idEstudiante);

}
