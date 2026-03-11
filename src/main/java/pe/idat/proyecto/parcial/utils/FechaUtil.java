package pe.idat.proyecto.parcial.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FechaUtil {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // Obtener fecha y hora actual formateada
    public static String fechaActualFormateada() {
        return LocalDateTime.now().format(FORMATO);
    }

    // Obtener fecha actual como LocalDateTime (para usarla directamente)
    public static LocalDateTime fechaActual() {
        return LocalDateTime.now();
    }

    // Formatear una fecha dada
    public static String formatear(LocalDateTime fecha) {
        return fecha.format(FORMATO);
    }
}
