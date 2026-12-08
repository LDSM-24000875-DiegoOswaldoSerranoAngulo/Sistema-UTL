package app.utl.sistemaUTL.Controller;

import app.utl.sistemaUTL.Model.ExpedInicial;
import app.utl.sistemaUTL.Service.ExpedInicialService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "api/v1/exped-inicial")
public class ExpedInicialController {

    private final ExpedInicialService service = new ExpedInicialService();

    @GetMapping("")
    public ResponseEntity<List<ExpedInicial>> getAll() throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExpedInicial> getById(@PathVariable int id) throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.obtenerPorId(id));
    }

    @PostMapping("")
    public ResponseEntity<Map<String, Object>> create(@RequestBody ExpedInicial exp) throws Exception {
        String fechaRev = exp.getFechaRevision() != null ? exp.getFechaRevision().toString() : null;
        int id = service.guardar(exp.isActaNacimiento(), exp.isCurp(), exp.isCertificadoBachillerato(),
                fechaRev, exp.getIdAspirante(), exp.getIdAdministrativo());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("mensaje", "Expediente inicial registrado correctamente.", "id", id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> update(@PathVariable int id, @RequestBody ExpedInicial exp) throws Exception {
        String fechaRev = exp.getFechaRevision() != null ? exp.getFechaRevision().toString() : null;
        service.actualizar(id, exp.isActaNacimiento(), exp.isCurp(), exp.isCertificadoBachillerato(),
                fechaRev, exp.getIdAdministrativo());
        return ResponseEntity.status(HttpStatus.OK)
                .body(Map.of("mensaje", "Expediente inicial actualizado correctamente."));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable int id) throws Exception {
        service.eliminar(id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(Map.of("mensaje", "Expediente inicial eliminado correctamente."));
    }
}