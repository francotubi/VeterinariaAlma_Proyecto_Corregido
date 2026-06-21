package CitasEV2.Citas.dto;

import CitasEV2.Citas.model.EstadoCita;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.FutureOrPresent;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Data
public class CitasRequestDTO {

    @NotNull(message = "El ID del paciente es obligatorio")
    private Long pacienteId;

    private Long doctorId;

    @NotNull(message = "La fecha es obligatoria")
    @FutureOrPresent(message = "La fecha no puede ser en el pasado")
    private LocalDate fechaCita;

    @NotNull(message = "La hora es obligatoria")
    private LocalTime horaCita;

    private String motivo;

    private List<CitaDetalleRequestDTO> detalles;

    private EstadoCita estado;

}
