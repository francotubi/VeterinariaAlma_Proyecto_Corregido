package PacienteCitas.demoPC.service;

import PacienteCitas.demoPC.dto.PacientesResponseDTO;
import PacienteCitas.demoPC.model.Pacientes;
import PacienteCitas.demoPC.repository.PacientesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PacientesService {

    @Autowired
    private PacientesRepository repository;

    public List<Pacientes> listarTodos() {
        return repository.findAll();
    }

    public Pacientes guardar(Pacientes paciente) {
        return repository.save(paciente);
    }

    public Pacientes buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }
    // Agrega esto en PacientesService.java
    private PacientesResponseDTO mapToDTO(Pacientes p) {
        return new PacientesResponseDTO(
                p.getId(),
                p.getNombre(),
                p.getEspecie(),
                p.getRaza(),
                p.getEdad()
        );
    }

    public List<PacientesResponseDTO> obtenerTodos() {
        return repository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public PacientesResponseDTO obtenerPorId(Long id) {
        return repository.findById(id)
                .map(this::mapToDTO)
                .orElse(null);
    }
}

