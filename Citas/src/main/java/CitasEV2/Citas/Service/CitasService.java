package CitasEV2.Citas.Service;


import CitasEV2.Citas.dto.CitaDTO;
import CitasEV2.Citas.client.PacienteClient;
import CitasEV2.Citas.client.PersonalMedicoClient;
import CitasEV2.Citas.dto.*;
import CitasEV2.Citas.model.CitaDetalle;
import CitasEV2.Citas.model.Citas;
import CitasEV2.Citas.model.EstadoCita; // Revisa que se llame así en tu model
import CitasEV2.Citas.Repository.CitasRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CitasService {
    @Autowired
    private final CitasRepository citasRepository;
    private final PacienteClient pacienteClient;
    private final PersonalMedicoClient personalMedicoClient;




    private void validarPaciente(Long pacienteId) {
        try {
            PacienteDTO paciente = pacienteClient.obtenerPacientePorId(pacienteId);
            if (paciente == null) {
                throw new RuntimeException("Paciente no encontrado");
            }
        } catch (Exception e) {
            throw new RuntimeException("Error: El micro de pacientes no responde o el ID es inválido");
        }
    }

    private void validarDoctor(Long doctorId) {
        try {
            DoctorDTO doctor = personalMedicoClient.obtenerDoctorPorId(doctorId);
            if (doctor == null) {
                throw new RuntimeException("El Doctor con ID " + doctorId + " no existe.");
            }
        } catch (Exception e) {
            throw new RuntimeException("Error de comunicación: El micro de Personal Médico no responde.");
        }
    }

    public CitasResponseDTO obtenerPorId(Long id) {
        // Buscamos la cita o lanzamos una excepción si no existe
        Citas cita = citasRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontró la cita con ID: " + id));

        // Retornamos la cita convertida a DTO con todos sus datos
        return mapToDTO(cita);
    }


    private CitasResponseDTO mapToDTO(Citas c) {
        CitasResponseDTO dto = new CitasResponseDTO();
        dto.setId(c.getId());
        dto.setPacienteId(c.getPacienteId());
        dto.setDoctorId(c.getDoctorId());
        dto.setFechaCita(c.getFechaCita());
        dto.setHoraCita(c.getHoraCita());
        dto.setMotivo(c.getMotivo());
        dto.setEstado(c.getEstado());


        if (c.getDetalles() != null && !c.getDetalles().isEmpty()) {
            List<CitaDetalleResponseDTO> detallesDTO = c.getDetalles().stream().map(d -> {
                CitaDetalleResponseDTO detDTO = new CitaDetalleResponseDTO();
                detDTO.setId(d.getId());
                detDTO.setProductoId(d.getProductoId());
                detDTO.setCantidad(d.getCantidad());
                detDTO.setIndicaciones(d.getIndicaciones());
                return detDTO;
            }).collect(Collectors.toList());
            dto.setDetalles(detallesDTO);
        }
        return dto;
    }


    public CitasResponseDTO guardar(CitasRequestDTO dto) {
        validarPaciente(dto.getPacienteId());
        //validarDoctor(dto.getDoctorId());

        Citas cita = new Citas();
        cita.setPacienteId(dto.getPacienteId());
        cita.setDoctorId(dto.getDoctorId());
        cita.setFechaCita(dto.getFechaCita());
        cita.setHoraCita(dto.getHoraCita());
        cita.setMotivo(dto.getMotivo());
        cita.setEstado(EstadoCita.PROGRAMADA);

        // Asociamos los remedios a la cita antes de guardar
        if (dto.getDetalles() != null && !dto.getDetalles().isEmpty()) {
            List<CitaDetalle> listaDetalles = dto.getDetalles().stream().map(d -> {
                CitaDetalle detalle = new CitaDetalle();
                detalle.setProductoId(d.getProductoId());
                detalle.setCantidad(d.getCantidad());
                detalle.setIndicaciones(d.getIndicaciones());
                detalle.setCita(cita); // Relación vital para la BD
                return detalle;
            }).collect(Collectors.toList());
            cita.setDetalles(listaDetalles);
        }

        return mapToDTO(citasRepository.save(cita));
    }

    public List<CitaDTO> obtenerTodasLasCitas() {
        List<Citas> listaEntidades = citasRepository.findAll();
        return listaEntidades.stream().map(cita -> {
            CitaDTO dto = new CitaDTO();
            dto.setId(cita.getId());
            dto.setPacienteId(cita.getPacienteId());
            dto.setDoctorId(cita.getDoctorId());
            dto.setFechaCita(cita.getFechaCita());
            dto.setHoraCita(cita.getHoraCita());
            dto.setMotivo(cita.getMotivo());
            dto.setEstado(cita.getEstado().name());

            // AQUÍ ESTÁ LA SOLUCIÓN AL ERROR LAZY:
            // Accedemos a los datos mientras la sesión sigue abierta
            dto.setDetalles(cita.getDetalles().stream()
                    .map(d -> d.getIndicaciones())
                    .toList());
            return dto;
        }).toList();
    }

    public CitasResponseDTO actualizarEstado(Long id, EstadoCita nuevoEstado) {
        Citas cita = citasRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada"));
        cita.setEstado(nuevoEstado);
        return mapToDTO(citasRepository.save(cita));
    }

    public CitaDTO convertirADTO(Citas cita) {
        CitaDTO dto = new CitaDTO();
        dto.setId(cita.getId());
        dto.setPacienteId(cita.getPacienteId());
        dto.setDoctorId(cita.getDoctorId());
        dto.setFechaCita(cita.getFechaCita());
        dto.setHoraCita(cita.getHoraCita());
        dto.setMotivo(cita.getMotivo());
        dto.setEstado(cita.getEstado().name());

        // Aquí resolvemos el error Lazy: extraemos los datos ahora
        dto.setDetalles(cita.getDetalles().stream()
                .map(d -> d.getIndicaciones()) // Ajusta según tu clase CitaDetalle
                .toList());
        return dto;
    }
}