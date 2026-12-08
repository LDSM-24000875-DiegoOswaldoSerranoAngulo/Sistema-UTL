package app.utl.sistemaUTL.Controller;

import app.utl.sistemaUTL.Model.ExamenDiagnostico;
import app.utl.sistemaUTL.Service.ExamenDiagnosticoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "api/v1/examen-diagnostico")
public class ExamenDiagnosticoController {

    private final ExamenDiagnosticoService service = new ExamenDiagnosticoService();

    @GetMapping("")
    public ResponseEntity<List<ExamenDiagnostico>> getAll() throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExamenDiagnostico> getById(@PathVariable int id) throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.obtenerPorId(id));
    }

    @PostMapping("")
    public ResponseEntity<Map<String, Object>> create(@RequestBody ExamenDiagnostico examen) throws Exception {
        String fecha = examen.getFechaExamen() != null ? examen.getFechaExamen().toString() : null;
        String inicio = examen.getHoraInicio() != null ? examen.getHoraInicio().toString() : null;
        String fin = examen.getHoraFin() != null ? examen.getHoraFin().toString() : null;
        int id = service.guardar(fecha, inicio, fin, examen.getCalificacion(),
                examen.getIdAspirante(), examen.getIdAula());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("mensaje", "Examen diagnóstico registrado correctamente.", "id", id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> update(@PathVariable int id, @RequestBody ExamenDiagnostico examen) throws Exception {
        String fecha = examen.getFechaExamen() != null ? examen.getFechaExamen().toString() : null;
        String inicio = examen.getHoraInicio() != null ? examen.getHoraInicio().toString() : null;
        String fin = examen.getHoraFin() != null ? examen.getHoraFin().toString() : null;
        service.actualizar(id, fecha, inicio, fin, examen.getCalificacion(), examen.getIdAula());
        return ResponseEntity.status(HttpStatus.OK)
                .body(Map.of("mensaje", "Examen diagnóstico actualizado correctamente."));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable int id) throws Exception {
        service.eliminar(id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(Map.of("mensaje", "Examen diagnóstico eliminado correctamente."));
    }
}