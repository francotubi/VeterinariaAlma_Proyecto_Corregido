package PacienteCitas.demoPC.Controller;

import PacienteCitas.demoPC.dto.PacientesResponseDTO;
import PacienteCitas.demoPC.service.PacientesService;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.CollectionModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/pacientes")
@RequiredArgsConstructor
public class PacientesController {

    private final PacientesService pacientesService;

    @GetMapping
    public ResponseEntity<CollectionModel<EntityModel<PacientesResponseDTO>>> listarTodos() {
        List<EntityModel<PacientesResponseDTO>> pacientes = pacientesService.obtenerTodos()
                .stream()
                .map(paciente -> EntityModel.of(paciente,
                        linkTo(methodOn(PacientesController.class).buscarPorId(paciente.getId())).withSelfRel(),
                        linkTo(methodOn(PacientesController.class).listarTodos()).withRel("todos")))
                .toList();

        return ResponseEntity.ok(CollectionModel.of(pacientes,
                linkTo(methodOn(PacientesController.class).listarTodos()).withSelfRel()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<PacientesResponseDTO>> buscarPorId(@PathVariable Long id) {
        PacientesResponseDTO encontrado = pacientesService.obtenerPorId(id);

        if (encontrado != null) {
            EntityModel<PacientesResponseDTO> recurso = EntityModel.of(encontrado,
                    linkTo(methodOn(PacientesController.class).buscarPorId(id)).withSelfRel(),
                    linkTo(methodOn(PacientesController.class).listarTodos()).withRel("todos"));

            return ResponseEntity.ok(recurso);
        }

        return ResponseEntity.notFound().build();
    }
}
