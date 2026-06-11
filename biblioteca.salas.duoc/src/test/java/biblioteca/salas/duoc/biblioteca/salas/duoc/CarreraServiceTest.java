package biblioteca.salas.duoc.biblioteca.salas.duoc;
import biblioteca.salas.duoc.biblioteca.salas.duoc.model.Carrera;
import biblioteca.salas.duoc.biblioteca.salas.duoc.repository.CarreraRepository;
import biblioteca.salas.duoc.biblioteca.salas.duoc.service.CarreraService;
import org.junit.jupiter.api.Test;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import java.util.List;
import java.util.Optional;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest

public class CarreraServiceTest {
    @Autowired
    private CarreraService carreraService;
    
    @MockBean
    private CarreraRepository carreraRepository;

    @Test
    public void testFindAll(){
        when (carreraRepository.findAll())
                .thenReturn(List.of(new Carrera("1", "Ingeniería")));
        List<Carrera> carreras = carreraService.findAll();
        assertNotNull(carreras);
        assertEquals(1, carreras.size());
    }
    @Test
    public void testFindByCodigo() {
        String codigo = "1";
        Carrera carrera = new Carrera(codigo, "Ingeniería");
        when(carreraRepository.findById(codigo))
            .thenReturn(Optional.of(carrera));

        Optional<Carrera> result = carreraService.findByCodigo(codigo);

        assertTrue(result.isPresent());
        assertEquals("Ingeniería", result.get().getNombre());
    }

    @Test
    public void testSave() {
        Carrera carrera = new Carrera("1", "Ingeniería");
        when(carreraRepository.save(carrera)).thenReturn(carrera);

        Carrera result = carreraService.save(carrera);

        assertNotNull(result);
        assertEquals("1", result.getCodigo());
    }
    @Test
    public void testDelete() {
        String codigo = "1";
        carreraService.delete(codigo);
        org.mockito.Mockito.verify(carreraRepository).deleteById(codigo);
    }



}
