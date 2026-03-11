package pe.idat.proyecto.parcial.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public abstract class Persona {

    private Long id;
    private String nombre;
    private String email;
    private String telefono;


}
