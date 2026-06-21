package PacienteCitas.demoPC.model;
import jakarta.persistence.*; // Este importa @Id, @OneToMany, CascadeType, etc.
import com.fasterxml.jackson.annotation.JsonManagedReference; // Para el JSON
import java.util.List; // Para que reconozca List<Paciente>
import lombok.*; // Para @Data, @NoArgsConstructor, etc.

@Entity
@Table(name = "clientes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Clientes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(unique = true, length = 20)
    private String rut;

    @Column(length = 20)
    private String telefono;

    @Column(length = 100)
    private String email;

    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Pacientes> pacientes;
}
