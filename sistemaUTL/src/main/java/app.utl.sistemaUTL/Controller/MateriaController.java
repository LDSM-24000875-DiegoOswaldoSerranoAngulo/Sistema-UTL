package app.utl.sistemaUTL.Controller;

import app.utl.sistemaUTL.Model.Materia;
import app.utl.sistemaUTL.Service.MateriaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "api/v1/materias")
public class MateriaController {

    private final MateriaService service = new MateriaService();

    @GetMapping("")
    public ResponseEntity<List<Materia>> getAll() throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Materia> getById(@PathVariable int id) throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.obtener(id));
    }

    @PostMapping("")
    public ResponseEntity<Map<String, String>> create(@RequestBody Materia item) throws Exception {
        service.guardar(item.getNombreMateria(), item.getTipoMateria());
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("mensaje", "Materia creada correctamente."));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> update(@PathVariable int id, @RequestBody Materia item) throws Exception {
        service.actualizar(id, item.getNombreMateria(), item.getTipoMateria());
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("mensaje", "Materia actualizada correctamente."));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable int id) throws Exception {
        service.eliminar(id);
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("mensaje", "Materia eliminada correctamente."));
    }
}
