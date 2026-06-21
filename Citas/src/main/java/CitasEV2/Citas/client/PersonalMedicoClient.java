package CitasEV2.Citas.client;



import CitasEV2.Citas.dto.DoctorDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// Asumimos que el micro de Personal Médico usará el puerto 8083
@FeignClient(name = "personal-medico-service", url = "http://localhost:8083/api/doctores")
public interface PersonalMedicoClient {

    @GetMapping("/{id}")
    DoctorDTO obtenerDoctorPorId(@PathVariable("id") Long id);
}
