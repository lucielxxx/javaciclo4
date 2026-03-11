package pe.idat.proyecto.parcial.dto;


import lombok.Data;
@Data

public class ClienteRequestDTO {

    private String nombre;
    private String email;
    private String telefono;
    // No incluimos ID ni tipoCliente porque el cliente no debe enviarlos
}
