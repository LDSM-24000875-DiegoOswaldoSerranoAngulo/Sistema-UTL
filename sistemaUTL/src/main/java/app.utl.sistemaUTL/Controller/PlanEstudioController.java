package app.utl.sistemaUTL.Controller;

import app.utl.sistemaUTL.Model.PlanEstudio;
import app.utl.sistemaUTL.Service.PlanEstudioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "api/v1/planes-estudio")
public class PlanEstudioController {

    private final PlanEstudioService service = new PlanEstudioService();

    @GetMapping("")
    public ResponseEntity<List<PlanEstudio>> getAll() throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlanEstudio> getById(@PathVariable int id) throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.obtener(id));
    }

    @PostMapping("")
    public ResponseEntity<Map<String, String>> create(@RequestBody PlanEstudio item) throws Exception {
        service.guardar(item.getNombrePlan(), String.valueOf(item.getAnio()));
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("mensaje", "Plan de estudio creado correctamente."));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> update(@PathVariable int id, @RequestBody PlanEstudio item) throws Exception {
        service.actualizar(id, item.getNombrePlan(), String.valueOf(item.getAnio()));
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("mensaje", "Plan de estudio actualizado correctamente."));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable int id) throws Exception {
        service.eliminar(id);
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("mensaje", "Plan de estudio eliminado correctamente."));
    }
}
