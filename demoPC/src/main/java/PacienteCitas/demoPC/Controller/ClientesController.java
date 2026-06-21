package PacienteCitas.demoPC.Controller;

import PacienteCitas.demoPC.dto.ClientesRequestDTO;
import PacienteCitas.demoPC.dto.ClientesResponseDTO;
import PacienteCitas.demoPC.service.ClientesService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
@Tag(name = "Clientes (Dueños)", description = "Operaciones para registrar, buscar y administrar a los dueños de las mascotas")
public class ClientesController {

    private final ClientesService clientesService;

    @PostMapping
    @Operation(summary = "Registrar un nuevo cliente", description = "Guarda en el sistema a un cliente junto con sus pacientes (mascotas) asociados en una sola operación.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Cliente y mascota(s) registrados exitosamente"),
            @ApiResponse(responseCode = "400", description = "Error de validación (Ej. RUT inválido o datos incompletos)"),
            @ApiResponse(responseCode = "401", description = "No autorizado (Faltan credenciales de administrador)")
    })
    public ResponseEntity<ClientesResponseDTO> registrar(@Valid @RequestBody ClientesRequestDTO dto) {
        ClientesResponseDTO guardado = clientesService.guardar(dto);
        return new ResponseEntity<>(guardado, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Obtener todos los clientes", description = "Devuelve una lista completa de todos los dueños registrados en la clínica, incluyendo la información de sus mascotas.")
    @ApiResponse(responseCode = "200", description = "Lista obtenida exitosamente")
    public ResponseEntity<List<ClientesResponseDTO>> listarTodos() {
        return ResponseEntity.ok(clientesService.obtenerTodos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar cliente por ID", description = "Permite buscar a un cliente específico utilizando su número identificador único de la base de datos.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cliente encontrado"),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado en los registros")
    })
    public ResponseEntity<ClientesResponseDTO> buscarPorId(@PathVariable Long id) {
        ClientesResponseDTO encontrado = clientesService.obtenerPorId(id);
        if (encontrado != null) {
            return ResponseEntity.ok(encontrado);
        }
        return ResponseEntity.notFound().build();
    }
}