package app.utl.sistemaUTL.Controller;

import app.utl.sistemaUTL.Model.Clase;
import app.utl.sistemaUTL.Service.ClaseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "api/v1/clase")
public class ClaseController {

    private final ClaseService service = new ClaseService();

    @GetMapping("")
    public ResponseEntity<List<Clase>> getAll() throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Clase> getById(@PathVariable int id) throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.obtenerPorId(id));
    }

    @PostMapping("")
    public ResponseEntity<Map<String, Object>> create(@RequestBody Clase clase) throws Exception {
        int id = service.guardar(clase.getIdGrupo(), clase.getIdMateria(), clase.getIdProfesor());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("mensaje", "Clase creada correctamente.", "id", id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> update(@PathVariable int id, @RequestBody Clase clase) throws Exception {
        service.actualizar(id, clase.getIdGrupo(), clase.getIdMateria(), clase.getIdProfesor());
        return ResponseEntity.status(HttpStatus.OK)
                .body(Map.of("mensaje", "Clase actualizada correctamente."));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable int id) throws Exception {
        service.eliminar(id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(Map.of("mensaje", "Clase eliminada correctamente."));
    }
}