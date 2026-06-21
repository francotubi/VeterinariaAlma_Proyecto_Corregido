package CitasEV2.Citas.model;



import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name = "citas")
@Data // <--- VITAL: Genera los Getters y Setters automáticamente
@NoArgsConstructor
@AllArgsConstructor
public class Citas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "paciente_id")
    private Long pacienteId;

    @Column(name = "doctor_id")
    private Long doctorId;

    private LocalDate fechaCita;
    private LocalTime horaCita;
    private String motivo;

    @Enumerated(EnumType.STRING)
    private EstadoCita estado;

    // La relación que agregamos antes
    @OneToMany(mappedBy = "cita", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CitaDetalle> detalles = new ArrayList<>();
}