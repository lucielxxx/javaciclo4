package pe.idat.proyecto.parcial.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.idat.proyecto.parcial.model.Solicitud;
import pe.idat.proyecto.parcial.repository.SolicitudRepository;
import pe.idat.proyecto.parcial.repository.ClienteRepository;
import pe.idat.proyecto.parcial.repository.TecnicoRepository;

import java.util.List;
@Service

public class SolicitudService {

    @Autowired
    private SolicitudRepository solicitudRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private TecnicoRepository tecnicoRepository;

    public Solicitud crearSolicitud(Solicitud solicitud) {
        // Validar descripción
        if (solicitud.getDescripcion() == null || solicitud.getDescripcion().trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción es obligatoria");
        }

        // Validar que el cliente exista
        if (solicitud.getClienteId() == null || !clienteRepository.existePorId(solicitud.getClienteId())) {
            throw new RuntimeException("El cliente especificado no existe");
        }

        // Si se asigna técnico, validar que exista
        if (solicitud.getTecnicoId() != null && !tecnicoRepository.existePorId(solicitud.getTecnicoId())) {
            throw new RuntimeException("El técnico especificado no existe");
        }

        // Establecer estado por defecto si no viene
        if (solicitud.getEstado() == null) {
            solicitud.setEstado("ABIERTO");
        }

        return solicitudRepository.guardar(solicitud);
    }

    public List<Solicitud> obtenerTodas() {
        return solicitudRepository.obtenerTodos();
    }

    public Solicitud obtenerPorId(Long id) {
        Solicitud solicitud = solicitudRepository.buscarPorId(id);
        if (solicitud == null) {
            throw new RuntimeException("Solicitud no encontrada con id: " + id);
        }
        return solicitud;
    }

    public Solicitud actualizarSolicitud(Long id, Solicitud solicitudActualizada) {
        if (!solicitudRepository.existePorId(id)) {
            throw new RuntimeException("No se puede actualizar: solicitud no encontrada con id: " + id);
        }

        // Validar descripción
        if (solicitudActualizada.getDescripcion() == null || solicitudActualizada.getDescripcion().trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción es obligatoria");
        }

        // Validar cliente
        if (solicitudActualizada.getClienteId() == null || !clienteRepository.existePorId(solicitudActualizada.getClienteId())) {
            throw new RuntimeException("El cliente especificado no existe");
        }

        // Validar técnico si se asigna
        if (solicitudActualizada.getTecnicoId() != null && !tecnicoRepository.existePorId(solicitudActualizada.getTecnicoId())) {
            throw new RuntimeException("El técnico especificado no existe");
        }

        solicitudActualizada.setId(id);
        return solicitudRepository.guardar(solicitudActualizada);
    }

    public void eliminarSolicitud(Long id) {
        if (!solicitudRepository.eliminarPorId(id)) {
            throw new RuntimeException("No se pudo eliminar: solicitud no encontrada con id: " + id);
        }
    }

}
