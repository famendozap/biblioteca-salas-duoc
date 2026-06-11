package biblioteca.salas.duoc.biblioteca.salas.duoc.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "sala")

public class Sala {
    @Id
    private Integer codigo;
    private String nombre;
    private Integer capacidad;
    private Integer idInstituto;

    @ManyToOne
    @JoinColumn(name = "id_tipo")
    private TipoSala tipoSala;

}
