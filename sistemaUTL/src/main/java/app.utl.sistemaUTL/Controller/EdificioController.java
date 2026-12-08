package app.utl.sistemaUTL.Controller;

import app.utl.sistemaUTL.Model.Edificio;
import app.utl.sistemaUTL.Service.EdificioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "api/v1/edificio")
public class EdificioController {

    private final EdificioService service = new EdificioService();

    // GET api/v1/edificio -> lista los edificios activos
    @GetMapping("")
    public ResponseEntity<List<Edificio>> getAll() throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.listar());
    }

    // GET api/v1/edificio/3 -> un edificio por id
    @GetMapping("/{id}")
    public ResponseEntity<Edificio> getById(@PathVariable int id) throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.obtener(id));
    }

    // POST api/v1/edificio  con body {"nombre": "Edificio A", "tipoEdificio": "Docencia", "idCampus": 1}
    // tipoEdificio es opcional (Docencia, Laboratorios o Administrativo)
    @PostMapping("")
    public ResponseEntity<Map<String, String>> create(@RequestBody Edificio edificio) throws Exception {
        service.guardar(edificio.getNombre(), edificio.getTipoEdificio(), edificio.getIdCampus());
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("mensaje", "Edificio creado correctamente."));
    }

    // PUT api/v1/edificio/3  con body {"nombre": "...", "tipoEdificio": "...", "idCampus": 1}
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> update(@PathVariable int id, @RequestBody Edificio edificio) throws Exception {
        service.actualizar(id, edificio.getNombre(), edificio.getTipoEdificio(), edificio.getIdCampus());
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("mensaje", "Edificio actualizado correctamente."));
    }

    // DELETE api/v1/edificio/3 -> borrado lógico (no deja si tiene aulas activas)
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable int id) throws Exception {
        service.eliminar(id);
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("mensaje", "Edificio eliminado correctamente."));
    }
}