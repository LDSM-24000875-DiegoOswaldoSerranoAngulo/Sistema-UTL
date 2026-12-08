package app.utl.sistemaUTL.Controller;

import app.utl.sistemaUTL.Model.CursoAdmision;
import app.utl.sistemaUTL.Service.CursoAdmisionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "api/v1/curso-admision")
public class CursoAdmisionController {

    private final CursoAdmisionService service = new CursoAdmisionService();

    @GetMapping("")
    public ResponseEntity<List<CursoAdmision>> getAll() throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CursoAdmision> getById(@PathVariable int id) throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.obtenerPorId(id));
    }

    @PostMapping("")
    public ResponseEntity<Map<String, Object>> create(@RequestBody CursoAdmision curso) throws Exception {
        String inicio = curso.getFechaInicio() != null ? curso.getFechaInicio().toString() : null;
        String fin = curso.getFechaFin() != null ? curso.getFechaFin().toString() : null;
        int id = service.guardar(curso.getTipoCurso(), inicio, fin, curso.getIdMateria(),
                curso.getIdProfesor(), curso.getIdAula(), curso.getIdPeriodo());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("mensaje", "Curso de admisión creado correctamente.", "id", id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> update(@PathVariable int id, @RequestBody CursoAdmision curso) throws Exception {
        String inicio = curso.getFechaInicio() != null ? curso.getFechaInicio().toString() : null;
        String fin = curso.getFechaFin() != null ? curso.getFechaFin().toString() : null;
        service.actualizar(id, curso.getTipoCurso(), inicio, fin, curso.getIdMateria(),
                curso.getIdProfesor(), curso.getIdAula(), curso.getIdPeriodo());
        return ResponseEntity.status(HttpStatus.OK)
                .body(Map.of("mensaje", "Curso de admisión actualizado correctamente."));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable int id) throws Exception {
        service.eliminar(id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(Map.of("mensaje", "Curso de admisión eliminado correctamente."));
    }
}