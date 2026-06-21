package PacienteCitas.demoPC.dto;

import lombok.*;
import java.util.List;

@Data @AllArgsConstructor @NoArgsConstructor
public class ClientesResponseDTO {
    private Long id;
    private String nombre;
    private String rut;
    private String telefono;
    private String email;
    private List<PacientesResponseDTO> pacientes;
}
