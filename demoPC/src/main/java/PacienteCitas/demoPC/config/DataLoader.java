package PacienteCitas.demoPC.config;

import PacienteCitas.demoPC.dto.ClientesRequestDTO;
import PacienteCitas.demoPC.dto.PacientesRequestDTO; // ¡Este es el DTO correcto!
import PacienteCitas.demoPC.service.ClientesService;
import net.datafaker.Faker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Transactional
@Component
public class DataLoader implements CommandLineRunner {

    private final ClientesService clientesService;

    public DataLoader(ClientesService clientesService) {
        this.clientesService = clientesService;
    }

    @Override
    public void run(String... args) throws Exception {
        if (clientesService.obtenerTodos().isEmpty()) {
            Faker faker = new Faker(new Locale("es"));

            System.out.println("⏳ DataFaker: Iniciando generación de clientes y mascotas...");

            for (int i = 0; i < 15; i++) {
                ClientesRequestDTO nuevoCliente = new ClientesRequestDTO();
                nuevoCliente.setNombre(faker.name().fullName());
                nuevoCliente.setRut(faker.number().digits(8) + "-" + faker.number().digit());
                nuevoCliente.setTelefono(faker.phoneNumber().cellPhone());
                nuevoCliente.setEmail(faker.internet().emailAddress());

                // Crear la lista usando el DTO que me mostraste: PacientesRequestDTO
                List<PacientesRequestDTO> listaPacientes = new ArrayList<>();

                int numMascotas = faker.number().numberBetween(1, 3);
                for (int j = 0; j < numMascotas; j++) {
                    PacientesRequestDTO p = new PacientesRequestDTO();
                    p.setNombre(faker.animal().name());
                    p.setEspecie(faker.options().option("Perro", "Gato"));
                    p.setRaza(faker.dog().breed());
                    p.setEdad(faker.number().numberBetween(1, 15));
                    listaPacientes.add(p);
                }

                nuevoCliente.setPacientes(listaPacientes);

                // Llamamos a tu método que ya tiene la lógica de guardar el cliente y los pacientes
                clientesService.guardar(nuevoCliente);
            }

            System.out.println("✅ DataFaker: ¡15 clientes y sus mascotas generados con éxito!");
        } else {
            System.out.println("⚡ DataFaker: La base de datos ya tiene información. Omitiendo generación.");
        }
    }
}