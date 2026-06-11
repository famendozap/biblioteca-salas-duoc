package biblioteca.salas.duoc.biblioteca.salas.duoc.model;
import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "reserva")


public class Reserva {
    @Id
    private Integer id;
    private LocalDate fechaSolicitada;
    private LocalDate horaSolicitada;
    private LocalDate horaCierre;
    private Integer estado;
    @ManyToOne
    @JoinColumn(name = "id_estudiante")
    private Estudiante estudiante;

    @ManyToOne
    @JoinColumn(name = "codigo_sala")
    private Sala sala;

}
