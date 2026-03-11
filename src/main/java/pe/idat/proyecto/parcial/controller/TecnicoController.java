package pe.idat.proyecto.parcial.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.idat.proyecto.parcial.model.Tecnico;
import pe.idat.proyecto.parcial.service.TecnicoService;
import java.util.List;
@RestController
@RequestMapping("/api/tecnicos")


public class TecnicoController {
    @Autowired
    private TecnicoService tecnicoService;
    @PostMapping
    public ResponseEntity<Tecnico> crearTecnico(@RequestBody Tecnico tecnico) {
        Tecnico nuevoTecnico = tecnicoService.guardarTecnico(tecnico);
        return new ResponseEntity<>(nuevoTecnico, HttpStatus.CREATED);
    }

    // READ ALL
    @GetMapping
    public List<Tecnico> obtenerTodos() {
        return tecnicoService.obtenerTodos();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Tecnico> obtenerPorId(@PathVariable Long id) {
        Tecnico tecnico = tecnicoService.obtenerPorId(id);
        return ResponseEntity.ok(tecnico);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Tecnico> actualizarTecnico(
            @PathVariable Long id,
            @RequestBody Tecnico tecnico) {
        Tecnico tecnicoActualizado = tecnicoService.actualizarTecnico(id, tecnico);
        return ResponseEntity.ok(tecnicoActualizado);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTecnico(@PathVariable Long id) {
        tecnicoService.eliminarTecnico(id);
        return ResponseEntity.noContent().build();
    }

    // PATCH - Cambiar disponibilidad (endpoint adicional)
    @PatchMapping("/{id}/disponibilidad")
    public ResponseEntity<Tecnico> cambiarDisponibilidad(
            @PathVariable Long id,
            @RequestParam boolean disponible) {
        Tecnico tecnico = tecnicoService.cambiarDisponibilidad(id, disponible);
        return ResponseEntity.ok(tecnico);
    }
}
