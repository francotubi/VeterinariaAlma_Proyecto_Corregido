package CitasEV2.Citas.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Data
public class CitaDTO {
    private Long id;
    private Long pacienteId;
    private Long doctorId;
    private LocalDate fechaCita;
    private LocalTime horaCita;
    private String motivo;
    private String estado;
    private List<String> detalles;
}
