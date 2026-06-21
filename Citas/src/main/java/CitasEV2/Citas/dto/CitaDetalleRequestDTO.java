package CitasEV2.Citas.dto;

import lombok.Data;

@Data
public class CitaDetalleRequestDTO {
    private Long productoId;
    private Integer cantidad;
    private String indicaciones;
}
