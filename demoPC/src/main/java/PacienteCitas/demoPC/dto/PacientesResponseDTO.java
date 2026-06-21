package PacienteCitas.demoPC.dto;
import lombok.*;

@Data @AllArgsConstructor @NoArgsConstructor
public class PacientesResponseDTO {
    private Long id;
    private String nombre;
    private String especie;
    private String raza;
    private Integer edad;
}
