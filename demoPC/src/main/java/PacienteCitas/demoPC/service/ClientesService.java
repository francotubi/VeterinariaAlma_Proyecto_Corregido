package PacienteCitas.demoPC.service;

import PacienteCitas.demoPC.model.Clientes;
import PacienteCitas.demoPC.model.Pacientes;
import PacienteCitas.demoPC.dto.ClientesRequestDTO;
import PacienteCitas.demoPC.dto.ClientesResponseDTO;
import PacienteCitas.demoPC.dto.PacientesResponseDTO;
import PacienteCitas.demoPC.repository.ClientesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClientesService {
    private final ClientesRepository clientesRepository;

    // EL MAPEO (Igual al del profe)
    private ClientesResponseDTO mapToDTO(Clientes c) {
        List<PacientesResponseDTO> pacientesDTO = c.getPacientes().stream()
                .map(p -> new PacientesResponseDTO(p.getId(), p.getNombre(), p.getEspecie(), p.getRaza(), p.getEdad()))
                .toList();

        return new ClientesResponseDTO(c.getId(), c.getNombre(), c.getRut(), c.getTelefono(), c.getEmail(), pacientesDTO);
    }
    @Transactional(readOnly = true)
    public List<ClientesResponseDTO> obtenerTodos() {
        return clientesRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }


    public ClientesResponseDTO obtenerPorId(Long id) {
        return clientesRepository.findById(id)
                .map(this::mapToDTO)
                .orElse(null);
    }

    // Reemplaza el método guardar en ClientesService.java
    public ClientesResponseDTO guardar(ClientesRequestDTO dto) {
        // 1. Creamos la Entidad Clientes (el objeto que entiende la BD)
        Clientes cliente = new Clientes();
        cliente.setNombre(dto.getNombre());
        cliente.setRut(dto.getRut());
        cliente.setTelefono(dto.getTelefono());
        cliente.setEmail(dto.getEmail());

        // 2. Si el DTO trae mascotas, las transformamos también a Entidades
        if (dto.getPacientes() != null) {
            List<Pacientes> listaEntidadesPacientes = dto.getPacientes().stream().map(pDto -> {
                Pacientes p = new Pacientes();
                p.setNombre(pDto.getNombre());
                p.setEspecie(pDto.getEspecie());
                p.setRaza(pDto.getRaza());
                p.setEdad(pDto.getEdad());
                p.setCliente(cliente); // IMPORTANTE: Vinculamos la mascota con el dueño
                return p;
            }).collect(Collectors.toList());

            cliente.setPacientes(listaEntidadesPacientes);
        }

        // 3. Guardamos la Entidad completa en Laragon
        Clientes guardado = clientesRepository.save(cliente);

        // 4. Transformamos el resultado de vuelta a ResponseDTO para el Controller
        return mapToDTO(guardado);
    }

}
