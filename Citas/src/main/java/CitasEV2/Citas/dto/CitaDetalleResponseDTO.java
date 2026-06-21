package CitasEV2.Citas.dto;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CitaDetalleResponseDTO {
    private Long id;
    private Long productoId;
    private Integer cantidad;
    private String indicaciones;
}
