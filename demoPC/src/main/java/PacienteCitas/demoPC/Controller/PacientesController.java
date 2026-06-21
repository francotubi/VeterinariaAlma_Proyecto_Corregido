package PacienteCitas.demoPC.Controller;

import PacienteCitas.demoPC.dto.PacientesResponseDTO;
import PacienteCitas.demoPC.service.PacientesService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
@RequiredArgsConstructor
public class PacientesController {

    private final PacientesService pacientesService;


    @GetMapping
    public ResponseEntity<List<PacientesResponseDTO>> listarTodos() {
        List<PacientesResponseDTO> lista = pacientesService.obtenerTodos();
        return ResponseEntity.ok(lista);
    }

    // ——— GET: Buscar una mascota específica por su ID ———
    @GetMapping("/{id}")
    public ResponseEntity<PacientesResponseDTO> buscarPorId(@PathVariable Long id) {
        PacientesResponseDTO encontrado = pacientesService.obtenerPorId(id);
        if (encontrado != null) {
            return ResponseEntity.ok(encontrado);
        }
        return ResponseEntity.notFound().build();
    }
}
