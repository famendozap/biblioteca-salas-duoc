package biblioteca.salas.duoc.biblioteca.salas.duoc.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "estudiante")

public class Estudiante {
    @Id
    private Integer id;
    private String run;
    private String nombres;
    private String correo;
    private Character jornada;
    private Integer telefono;

    @ManyToOne
    @JoinColumn(name = "codigo_carrera")
    private Carrera carrera;

}
