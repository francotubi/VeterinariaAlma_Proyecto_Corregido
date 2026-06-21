package CitasEV2.Citas.dto;



import CitasEV2.Citas.model.EstadoCita; // Revisa si es EstadoCita o EstadoCitas
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CitasResponseDTO {
    private Long id;
    private Long pacienteId;
    private Long doctorId;
    private LocalDate fechaCita;
    private LocalTime horaCita;
    private String motivo;
    private EstadoCita estado;

    // Lista de los remedios o insumos usados
    private List<CitaDetalleResponseDTO> detalles;
}
