package CitasEV2.Citas.controller;



import CitasEV2.Citas.dto.CitaDTO;
import CitasEV2.Citas.dto.CitasRequestDTO;
import CitasEV2.Citas.dto.CitasResponseDTO;
import CitasEV2.Citas.Service.CitasService;
import CitasEV2.Citas.model.EstadoCita;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/citas")
@RequiredArgsConstructor // Genera el constructor para el Service (estilo Duoc)
@Tag(name = "Citas", description = "Gestión de citas médicas")
public class CitasController {

    private final CitasService citasService;

    // ——— POST: Agendar una nueva cita ———
    // Este método activará la validación Feign en el Service
    @PostMapping
    public ResponseEntity<CitasResponseDTO> agendar(@Valid @RequestBody CitasRequestDTO dto) {
        CitasResponseDTO guardada = citasService.guardar(dto);
        return new ResponseEntity<>(guardada, HttpStatus.CREATED);
    }

    // ——— GET: Listar todas las citas agendadas ———
    // Cambia esto en CitasController
    @GetMapping
    public ResponseEntity<List<CitaDTO>> listarTodas() { // Cambia CitasResponseDTO por CitaDTO
        List<CitaDTO> lista = citasService.obtenerTodasLasCitas();
        return ResponseEntity.ok(lista);
    }
    @PatchMapping("/{id}/estado")
    public ResponseEntity<CitasResponseDTO> cambiarEstado(
            @PathVariable Long id,
            @RequestParam EstadoCita nuevoEstado) {
        return ResponseEntity.ok(citasService.actualizarEstado(id, nuevoEstado));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CitasResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(citasService.obtenerPorId(id));
    }
}


