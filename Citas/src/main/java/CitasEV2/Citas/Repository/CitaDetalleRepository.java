package CitasEV2.Citas.Repository;



import CitasEV2.Citas.model.CitaDetalle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CitaDetalleRepository extends JpaRepository<CitaDetalle, Long> {
}
