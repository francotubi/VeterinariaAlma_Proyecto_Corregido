package CitasEV2.Citas.model;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cita_detalles")
@Data @NoArgsConstructor @AllArgsConstructor
public class CitaDetalle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne // Muchas líneas de detalle pertenecen a una Cita
    @JoinColumn(name = "cita_id", nullable = false)
    private Citas cita;

    private Long productoId;
    private Integer cantidad;
    private String indicaciones;
}
