package pe.idat.proyecto.parcial.repository;
import org.springframework.stereotype.Repository;
import pe.idat.proyecto.parcial.model.Solicitud;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class SolicitudRepository {
    private final Map<Long, Solicitud> solicitudes = new ConcurrentHashMap<>();
    private Long idActual = 1L;


    public Solicitud guardar(Solicitud solicitud) {
        if (solicitud.getId() == null) {
            solicitud.setId(idActual++);
        }
        solicitudes.put(solicitud.getId(), solicitud);
        return solicitud;
    }

    public List<Solicitud> obtenerTodos() {
        return new ArrayList<>(solicitudes.values());
    }

    public Solicitud buscarPorId(Long id) {
        return solicitudes.get(id);
    }

    public boolean eliminarPorId(Long id) {
        return solicitudes.remove(id) != null;
    }

    public boolean existePorId(Long id) {
        return solicitudes.containsKey(id);
    }
}
