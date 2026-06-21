package CitasEV2.Citas.client;

import CitasEV2.Citas.config.FeignConfig;
import CitasEV2.Citas.dto.PacienteDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// El name debe ser el del otro microservicio, y la url la sacamos del properties
@FeignClient(name = "pacientes-service", configuration = FeignConfig.class)
public interface PacienteClient {

    @GetMapping("/api/pacientes/{id}")
    PacienteDTO obtenerPacientePorId(@PathVariable("id") Long id);
}
