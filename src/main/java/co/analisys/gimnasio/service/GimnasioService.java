package co.analisys.gimnasio.service;

import co.analisys.gimnasio.client.EntrenadorClient;
import co.analisys.gimnasio.dto.EntrenadorDTO;
import co.analisys.gimnasio.model.Clase;
import co.analisys.gimnasio.repository.ClaseRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GimnasioService {

    private static final Logger log = LoggerFactory.getLogger(GimnasioService.class);

    @Autowired
    private ClaseRepository claseRepository;
    @Autowired
    private EntrenadorClient entrenadorClient;

    public Clase programarClase(Clase clase) {
        Clase guardada = claseRepository.save(clase);
        if (guardada.getEntrenadorId() != null) {
            EntrenadorDTO entrenador = consultarEntrenador(guardada.getEntrenadorId());
            if (entrenador != null) {
                log.info("Clase {} programada con el entrenador {} ({})",
                        guardada.getId(), entrenador.getNombre(), entrenador.getEspecialidad());
            } else {
                log.warn("Clase {} programada con entrenadorId {} no encontrado en ms-entrenadores",
                        guardada.getId(), guardada.getEntrenadorId());
            }
        }
        return guardada;
    }

    public List<Clase> obtenerTodasClases() {
        return claseRepository.findAll();
    }

    public EntrenadorDTO consultarEntrenador(Long entrenadorId) {
        try {
            return entrenadorClient.obtenerEntrenador(entrenadorId);
        } catch (Exception e) {
            log.warn("No se pudo consultar el entrenador {} en ms-entrenadores: {}",
                    entrenadorId, e.getMessage());
            return null;
        }
    }
}
