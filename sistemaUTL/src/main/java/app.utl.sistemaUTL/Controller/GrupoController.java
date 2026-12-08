package app.utl.sistemaUTL.Controller;

import app.utl.sistemaUTL.Model.Grupo;
import app.utl.sistemaUTL.Service.GrupoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "api/v1/grupo")
public class GrupoController {

    private final GrupoService service = new GrupoService();

    @GetMapping("")
    public ResponseEntity<List<Grupo>> getAll() throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Grupo> getById(@PathVariable int id) throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.obtenerPorId(id));
    }

    @PostMapping("")
    public ResponseEntity<Map<String, Object>> create(@RequestBody Grupo grupo) throws Exception {
        int id = service.guardar(grupo.getNombreGrupo(), grupo.getCuatrimestre(),
                grupo.getIdCarrera(), grupo.getIdPeriodo());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("mensaje", "Grupo creado correctamente.", "id", id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> update(@PathVariable int id, @RequestBody Grupo grupo) throws Exception {
        service.actualizar(id, grupo.getNombreGrupo(), grupo.getCuatrimestre(),
                grupo.getIdCarrera(), grupo.getIdPeriodo());
        return ResponseEntity.status(HttpStatus.OK)
                .body(Map.of("mensaje", "Grupo actualizado correctamente."));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable int id) throws Exception {
        service.eliminar(id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(Map.of("mensaje", "Grupo eliminado correctamente."));
    }
}