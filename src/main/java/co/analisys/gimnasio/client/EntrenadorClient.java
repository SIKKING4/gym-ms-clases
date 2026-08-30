package co.analisys.gimnasio.client;

import co.analisys.gimnasio.dto.EntrenadorDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class EntrenadorClient {

    private final RestTemplate restTemplate;
    private final String entrenadoresBaseUrl;

    public EntrenadorClient(RestTemplate restTemplate,
                            @Value("${entrenadores.base-url}") String entrenadoresBaseUrl) {
        this.restTemplate = restTemplate;
        this.entrenadoresBaseUrl = entrenadoresBaseUrl;
    }

    public EntrenadorDTO obtenerEntrenador(Long id) {
        return restTemplate.getForObject(
                entrenadoresBaseUrl + "/api/gimnasio/entrenadores/" + id,
                EntrenadorDTO.class);
    }
}
