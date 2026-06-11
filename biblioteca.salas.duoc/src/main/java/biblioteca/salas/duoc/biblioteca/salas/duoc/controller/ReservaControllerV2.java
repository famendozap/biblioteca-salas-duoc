package biblioteca.salas.duoc.biblioteca.salas.duoc.controller;

import biblioteca.salas.duoc.biblioteca.salas.duoc.assemblers.ReservaModelAssembler;
import biblioteca.salas.duoc.biblioteca.salas.duoc.model.Reserva;
import biblioteca.salas.duoc.biblioteca.salas.duoc.service.ReservaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.MediaTypes;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Date;
import java.time.LocalDate;
import org.springframework.http.ResponseEntity;
import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/v2/reservas")
public class ReservaControllerV2 {

    @Autowired
    private ReservaService reservaService;

    @Autowired
    private ReservaModelAssembler assembler;

    @GetMapping(produces = MediaTypes.HAL_JSON_VALUE)
    public CollectionModel<EntityModel<Reserva>> getAll() {
        List<EntityModel<Reserva>> reservas = reservaService.findAll().stream()
                .map(assembler::toModel)
                .collect(Collectors.toList());

        return CollectionModel.of(reservas,
                linkTo(methodOn(ReservaControllerV2.class).getAll()).withSelfRel());
    }

    @GetMapping(value = "/{id}", produces = MediaTypes.HAL_JSON_VALUE)
    public EntityModel<Reserva> getById(@PathVariable Integer id) {
        Reserva reserva = reservaService.findById(id).orElse(null);
        return assembler.toModel(reserva);
    }
    @GetMapping(value = "/sala/{codigoSala}", produces = MediaTypes.HAL_JSON_VALUE)
public CollectionModel<EntityModel<Reserva>> getReservasBySala(@PathVariable Integer codigoSala) {
    List<EntityModel<Reserva>> reservas = reservaService.findBySalaCodigo(codigoSala).stream()
            .map(assembler::toModel)
            .collect(Collectors.toList());
    return CollectionModel.of(reservas,
            linkTo(methodOn(ReservaControllerV2.class).getReservasBySala(codigoSala)).withSelfRel());
}

@GetMapping(value = "/fecha/{fecha}", produces = MediaTypes.HAL_JSON_VALUE)
public CollectionModel<EntityModel<Reserva>> getReservasByFecha(@PathVariable String fecha) {
    LocalDate date = LocalDate.parse(fecha);
    List<EntityModel<Reserva>> reservas = reservaService.findByFechaSolicitada(date).stream()
            .map(assembler::toModel)
            .collect(Collectors.toList());
    return CollectionModel.of(reservas,
            linkTo(methodOn(ReservaControllerV2.class).getReservasByFecha(fecha)).withSelfRel());
}

@GetMapping(value = "/estado/{estado}", produces = MediaTypes.HAL_JSON_VALUE)
public CollectionModel<EntityModel<Reserva>> getReservasByEstado(@PathVariable Integer estado) {
    List<EntityModel<Reserva>> reservas = reservaService.findByEstado(estado).stream()
            .map(assembler::toModel)
            .collect(Collectors.toList());
    return CollectionModel.of(reservas,
            linkTo(methodOn(ReservaControllerV2.class).getReservasByEstado(estado)).withSelfRel());
}

@GetMapping(value = "/fechas/{start}/{end}", produces = MediaTypes.HAL_JSON_VALUE)
public CollectionModel<EntityModel<Reserva>> getReservasBetweenFechas(@PathVariable String start, @PathVariable String end) {
    LocalDate startDate = LocalDate.parse(start);
    LocalDate endDate = LocalDate.parse(end);
    List<EntityModel<Reserva>> reservas = reservaService.findByFechaSolicitadaBetween(startDate, endDate).stream()
            .map(assembler::toModel)
            .collect(Collectors.toList());
    return CollectionModel.of(reservas,
            linkTo(methodOn(ReservaControllerV2.class).getReservasBetweenFechas(start, end)).withSelfRel());
}

@GetMapping(value = "/estudiante/{idEstudiante}/total", produces = MediaTypes.HAL_JSON_VALUE)
public ResponseEntity<Long> getTotalReservasByEstudiante(@PathVariable Integer idEstudiante) {
    long total = reservaService.countByEstudianteId(idEstudiante);
    return ResponseEntity.ok(total);
}

}