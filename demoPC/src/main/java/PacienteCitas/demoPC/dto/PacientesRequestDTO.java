package PacienteCitas.demoPC.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;


@Data @NoArgsConstructor @AllArgsConstructor
public class PacientesRequestDTO {

    @NotBlank(message = "El nombre de la mascota no puede estar vacío")
    private String nombre;

    @NotBlank(message = "Debe especificar la especie (Perro, Gato, etc.)")
    private String especie;

    private String raza;

    @NotNull(message = "La edad es obligatoria")
    private Integer edad;
}
