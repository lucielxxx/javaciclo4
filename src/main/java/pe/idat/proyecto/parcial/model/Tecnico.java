package pe.idat.proyecto.parcial.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.format.SignStyle;

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class Tecnico  {
    private Long id;
    private String nombre;
    private String email;
    private String telefono;
    private String especialidad;
    private boolean disponible; //true - false


}
