package pe.idat.proyecto.parcial.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.idat.proyecto.parcial.model.Tecnico;
import pe.idat.proyecto.parcial.repository.TecnicoRepository;
import java.util.List;
@Service


public class TecnicoService {

    @Autowired
    private TecnicoRepository tecnicoRepository;

    public Tecnico guardarTecnico(Tecnico tecnico) {
        // Validaciones básicas
        if (tecnico.getNombre() == null || tecnico.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del técnico es obligatorio");
        }
        if (tecnico.getEmail() == null || !tecnico.getEmail().contains("@")) {
            throw new IllegalArgumentException("Email inválido");
        }
        if (tecnico.getEspecialidad() == null || tecnico.getEspecialidad().trim().isEmpty()) {
            throw new IllegalArgumentException("La especialidad es obligatoria");
        }
        // Por defecto, un nuevo técnico está disponible
        tecnico.setDisponible(true);
        return tecnicoRepository.guardar(tecnico);
    }

    public List<Tecnico> obtenerTodos() {
        return tecnicoRepository.obtenerTodos();
    }

    public Tecnico obtenerPorId(Long id) {
        Tecnico tecnico = tecnicoRepository.buscarPorId(id);
        if (tecnico == null) {
            throw new RuntimeException("Técnico no encontrado con id: " + id);
        }
        return tecnico;
    }

    public Tecnico actualizarTecnico(Long id, Tecnico tecnicoActualizado) {
        if (!tecnicoRepository.existePorId(id)) {
            throw new RuntimeException("No se puede actualizar: técnico no encontrado con id: " + id);
        }
        // Validar datos
        if (tecnicoActualizado.getNombre() == null || tecnicoActualizado.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del técnico es obligatorio");
        }
        tecnicoActualizado.setId(id);
        return tecnicoRepository.guardar(tecnicoActualizado);
    }

    public void eliminarTecnico(Long id) {
        if (!tecnicoRepository.eliminarPorId(id)) {
            throw new RuntimeException("No se pudo eliminar: técnico no encontrado con id: " + id);
        }
    }

    // Método adicional: cambiar disponibilidad
    public Tecnico cambiarDisponibilidad(Long id, boolean disponible) {
        Tecnico tecnico = obtenerPorId(id);
        tecnico.setDisponible(disponible);
        return tecnicoRepository.guardar(tecnico);
    }
}
