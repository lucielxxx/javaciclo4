package pe.idat.proyecto.parcial.model;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor

public class Solicitud {

    private Long id;
    private String descripcion;
    private String fechaCreacion;   // Podrías usar LocalDate, pero String es más simple por ahora
    private String estado;           // Ej: "ABIERTO", "EN_PROCESO", "CERRADO"
    private Long clienteId;          // Relación con Cliente
    private Long tecnicoId;           // Relación con Técnico (puede ser null)
    private String respuesta;         // Respuesta del técnico (opcional)
}
