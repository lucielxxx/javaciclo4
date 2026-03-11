package pe.idat.proyecto.parcial.repository;

import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Repository;
import pe.idat.proyecto.parcial.model.Tecnico;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class TecnicoRepository {

    private final Map<Long, Tecnico> tecnicos = new ConcurrentHashMap<>();
    private Long idActual = 1L;

    public Tecnico guardar(Tecnico tecnico) {
        if (tecnico.getId() == null) {
            tecnico.setId(idActual++);
        }
        tecnicos.put(tecnico.getId(), tecnico);
        return tecnico;
    }

    public List<Tecnico> obtenerTodos() {
        return new ArrayList<>(tecnicos.values());
    }

    public Tecnico buscarPorId(Long id) {
        return tecnicos.get(id);
    }

    public boolean eliminarPorId(Long id) {
        return tecnicos.remove(id) != null;
    }

    public boolean existePorId(Long id) {
        return tecnicos.containsKey(id);
    }

}
