package PacienteCitas.demoPC.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;
import lombok.*;
import java.util.List;


@Data @NoArgsConstructor @AllArgsConstructor
public class ClientesRequestDTO {
    @NotBlank(message = "El nombre del dueño no puede estar vacío")
    private String nombre;

    @NotBlank(message = "El RUT es obligatorio")
    private String rut;

    // teléfono es opcional como en el ejemplo del profe
    private String telefono;

    @Email(message = "Debe ingresar un correo válido")
    private String email;

    private List<PacientesRequestDTO> pacientes;
}
