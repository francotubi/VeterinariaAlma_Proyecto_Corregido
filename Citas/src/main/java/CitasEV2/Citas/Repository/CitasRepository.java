package CitasEV2.Citas.Repository;



import org.springframework.data.jpa.repository.EntityGraph;
import CitasEV2.Citas.model.Citas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CitasRepository extends JpaRepository<Citas, Long> {
    @EntityGraph(attributePaths = {"detalles"})
    List<Citas> findAll();
}
