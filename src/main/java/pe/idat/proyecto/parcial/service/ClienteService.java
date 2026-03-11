package pe.idat.proyecto.parcial.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.idat.proyecto.parcial.dto.ClienteRequestDTO;
import pe.idat.proyecto.parcial.dto.ClienteResponseDTO;
import pe.idat.proyecto.parcial.model.Cliente;
import pe.idat.proyecto.parcial.repository.ClienteRepository;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    // Método privado para convertir Entidad → ResponseDTO
    private ClienteResponseDTO convertirAResponseDTO(Cliente cliente) {
        ClienteResponseDTO dto = new ClienteResponseDTO();
        dto.setId(cliente.getId());
        dto.setNombre(cliente.getNombre());
        dto.setEmail(cliente.getEmail());
        dto.setTelefono(cliente.getTelefono());
        return dto;
    }

    // Método privado para convertir RequestDTO → Entidad
    private Cliente convertirAEntidad(ClienteRequestDTO requestDTO) {
        Cliente cliente = new Cliente();
        cliente.setNombre(requestDTO.getNombre());
        cliente.setEmail(requestDTO.getEmail());
        cliente.setTelefono(requestDTO.getTelefono());
        return cliente;
    }

    public ClienteResponseDTO guardarCliente(ClienteRequestDTO requestDTO) {
        // Validaciones
        if (requestDTO.getNombre() == null || requestDTO.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente es obligatorio");
        }

        // Convertir DTO → Entidad
        Cliente cliente = convertirAEntidad(requestDTO);

        // Guardar (el repositorio devuelve Entidad)
        Cliente nuevoCliente = clienteRepository.guardar(cliente);

        // Convertir Entidad → ResponseDTO y devolver
        return convertirAResponseDTO(nuevoCliente);
    }

    public List<ClienteResponseDTO> obtenerTodos() {
        return clienteRepository.obtenerTodos()
                .stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    public ClienteResponseDTO obtenerPorId(Long id) {
        Cliente cliente = clienteRepository.buscarPorId(id);
        if (cliente == null) {
            throw new RuntimeException("Cliente no encontrado con id: " + id);
        }
        return convertirAResponseDTO(cliente);
    }

    public ClienteResponseDTO actualizarCliente(Long id, ClienteRequestDTO requestDTO) {
        if (!clienteRepository.existePorId(id)) {
            throw new RuntimeException("No se puede actualizar: cliente no encontrado con id: " + id);
        }

        // Convertir DTO → Entidad
        Cliente cliente = convertirAEntidad(requestDTO);
        cliente.setId(id);

        // Guardar cambios
        Cliente clienteActualizado = clienteRepository.guardar(cliente);

        // Convertir a ResponseDTO
        return convertirAResponseDTO(clienteActualizado);
    }

    public void eliminarCliente(Long id) {
        if (!clienteRepository.eliminarPorId(id)) {
            throw new RuntimeException("No se pudo eliminar: cliente no encontrado con id: " + id);
        }
    }
}