package CitasEV2.Citas.config;

import CitasEV2.Citas.Service.CitasService;
import CitasEV2.Citas.dto.CitaDetalleRequestDTO;
import CitasEV2.Citas.dto.CitasRequestDTO;
import CitasEV2.Citas.model.EstadoCita;
import net.datafaker.Faker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;

@Transactional
@Component
public class DataLoader implements CommandLineRunner {

    private final CitasService citasService;

    public DataLoader(CitasService citasService) {
        this.citasService = citasService;
    }

    @Override
    public void run(String... args) throws Exception {
        if (citasService.obtenerTodasLasCitas().isEmpty()) {
            Faker faker = new Faker(new Locale("es"));
            Random random = new Random();

            System.out.println("⏳ DataFaker: Iniciando generación de citas...");

            for (int i = 0; i < 10; i++) {
                CitasRequestDTO dto = new CitasRequestDTO();


                // Usamos IDs del 1 al 15 (asumiendo que ya generaste clientes en el otro micro)
                dto.setPacienteId((long) random.nextInt(15) + 1);
                dto.setDoctorId(1L); // ID genérico de doctor para la prueba
                dto.setFechaCita(LocalDate.now().plusDays(random.nextInt(5)));
                dto.setHoraCita(LocalTime.of(random.nextInt(8) + 9, 0)); // Horas entre 09:00 y 17:00
                dto.setMotivo(faker.medical().symptoms());
                EstadoCita[] estados = EstadoCita.values();
                dto.setEstado(estados[random.nextInt(estados.length)]);
// ...

                // Generar detalles (remedios/indicaciones)
                List<CitaDetalleRequestDTO> detalles = new ArrayList<>();
                CitaDetalleRequestDTO detalle = new CitaDetalleRequestDTO();
                detalle.setProductoId((long) random.nextInt(100) + 1);
                detalle.setCantidad(random.nextInt(3) + 1);
                detalle.setIndicaciones(faker.medical().medicineName());
                detalles.add(detalle);

                dto.setDetalles(detalles);

                try {
                    citasService.guardar(dto);
                } catch (Exception e) {
                    System.err.println("⚠️ No se pudo crear cita para paciente ID " + dto.getPacienteId() + ": " + e.getMessage());
                }
            }
            System.out.println("✅ DataFaker: ¡Citas generadas con éxito!");
        }
    }
}
