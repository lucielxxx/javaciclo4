package pe.idat.proyecto.parcial.dto;
import lombok.Data;
@Data

public class ClienteResponseDTO {
    private Long id;
    private String nombre;
    private String email;
    private String telefono;
    // Podrías incluir solo los campos que quieras exponer
}
