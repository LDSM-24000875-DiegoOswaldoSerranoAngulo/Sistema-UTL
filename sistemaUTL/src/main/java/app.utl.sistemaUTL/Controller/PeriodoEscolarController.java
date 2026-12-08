package app.utl.sistemaUTL.Controller;

import app.utl.sistemaUTL.Model.PeriodoEscolar;
import app.utl.sistemaUTL.Service.PeriodoEscolarService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "api/v1/periodos")
public class PeriodoEscolarController {

    private final PeriodoEscolarService service = new PeriodoEscolarService();

    @GetMapping("")
    public ResponseEntity<List<PeriodoEscolar>> getAll() throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PeriodoEscolar> getById(@PathVariable int id) throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.obtener(id));
    }

    @PostMapping("")
    public ResponseEntity<Map<String, String>> create(@RequestBody PeriodoEscolar item) throws Exception {
        String inicio = item.getFechaInicio() != null ? item.getFechaInicio().toString() : null;
        String fin = item.getFechaFin() != null ? item.getFechaFin().toString() : null;
        service.guardar(item.getNombrePeriodo(), inicio, fin);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("mensaje", "Periodo escolar creado correctamente."));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> update(@PathVariable int id, @RequestBody PeriodoEscolar item) throws Exception {
        String inicio = item.getFechaInicio() != null ? item.getFechaInicio().toString() : null;
        String fin = item.getFechaFin() != null ? item.getFechaFin().toString() : null;
        service.actualizar(id, item.getNombrePeriodo(), inicio, fin);
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("mensaje", "Periodo escolar actualizado correctamente."));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable int id) throws Exception {
        service.eliminar(id);
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("mensaje", "Periodo escolar eliminado correctamente."));
    }
}
