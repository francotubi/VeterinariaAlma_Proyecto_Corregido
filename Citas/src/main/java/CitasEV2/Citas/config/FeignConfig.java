package CitasEV2.Citas.config;

import feign.RequestInterceptor;
import feign.auth.BasicAuthRequestInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignConfig {

    @Bean
    public RequestInterceptor basicAuthRequestInterceptor() {
        // Estas son las credenciales que definimos en el application.yml de Pacientes
        return new BasicAuthRequestInterceptor("scarleth", "123");
    }
}
