package app.utl.sistemaUTL.Controller;

import app.utl.sistemaUTL.Model.Aula;
import app.utl.sistemaUTL.Service.AulaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "api/v1/aula")
public class AulaController {

    private final AulaService service = new AulaService();

    // GET api/v1/aula -> lista las aulas activas
    @GetMapping("")
    public ResponseEntity<List<Aula>> getAll() throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.listar());
    }

    // GET api/v1/aula/3 -> un aula por id
    @GetMapping("/{id}")
    public ResponseEntity<Aula> getById(@PathVariable int id) throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.obtener(id));
    }

    // POST api/v1/aula  con body {"numeroAula": "A-101", "tipoAula": "Salon", "idEdificio": 1}
    // tipoAula es opcional (Salon, Laboratorio de computo o Auditorio)
    @PostMapping("")
    public ResponseEntity<Map<String, String>> create(@RequestBody Aula aula) throws Exception {
        service.guardar(aula.getNumeroAula(), aula.getTipoAula(), aula.getIdEdificio());
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("mensaje", "Aula creada correctamente."));
    }

    // PUT api/v1/aula/3  con body {"numeroAula": "...", "tipoAula": "...", "idEdificio": 1}
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> update(@PathVariable int id, @RequestBody Aula aula) throws Exception {
        service.actualizar(id, aula.getNumeroAula(), aula.getTipoAula(), aula.getIdEdificio());
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("mensaje", "Aula actualizada correctamente."));
    }

    // DELETE api/v1/aula/3 -> borrado lógico (no deja si está en uso)
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable int id) throws Exception {
        service.eliminar(id);
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("mensaje", "Aula eliminada correctamente."));
    }
}