package app.utl.sistemaUTL.Controller;

import app.utl.sistemaUTL.Model.Inscripcion;
import app.utl.sistemaUTL.Service.InscripcionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

// inscripcion no tiene un id propio: la llave es alumno + clase,
// por eso las rutas que apuntan a un registro llevan los dos ids.
@RestController
@RequestMapping(path = "api/v1/inscripcion")
public class InscripcionController {

    private final InscripcionService service = new InscripcionService();

    // GET api/v1/inscripcion -> lista las inscripciones (con matrícula, alumno, materia y grupo)
    @GetMapping("")
    public ResponseEntity<List<Inscripcion>> getAll() throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.listar());
    }

    // GET api/v1/inscripcion/1/2 -> la inscripción del alumno 1 en la clase 2
    @GetMapping("/{idAlumno}/{idClase}")
    public ResponseEntity<Inscripcion> getByIds(@PathVariable int idAlumno, @PathVariable int idClase) throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.obtener(idAlumno, idClase));
    }

    // POST api/v1/inscripcion  con body {"idAlumno": 1, "idClase": 2}
    // calificacionFinal es opcional (al inscribir normalmente aún no hay nota)
    @PostMapping("")
    public ResponseEntity<Map<String, String>> create(@RequestBody Inscripcion inscripcion) throws Exception {
        service.guardar(inscripcion.getIdAlumno(), inscripcion.getIdClase(), calificacion(inscripcion));
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("mensaje", "Alumno inscrito correctamente."));
    }

    // PUT api/v1/inscripcion/1/2  con body {"calificacionFinal": 85.5}
    // (solo se puede cambiar la calificación; con null se borra)
    @PutMapping("/{idAlumno}/{idClase}")
    public ResponseEntity<Map<String, String>> update(@PathVariable int idAlumno, @PathVariable int idClase,
                                                      @RequestBody Inscripcion inscripcion) throws Exception {
        service.actualizar(idAlumno, idClase, calificacion(inscripcion));
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("mensaje", "Calificación actualizada correctamente."));
    }

    // DELETE api/v1/inscripcion/1/2 -> quita la inscripción (borrado físico; no deja si ya tiene calificación)
    @DeleteMapping("/{idAlumno}/{idClase}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable int idAlumno, @PathVariable int idClase) throws Exception {
        service.eliminar(idAlumno, idClase);
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("mensaje", "Inscripción eliminada correctamente."));
    }

    // El modelo guarda la calificación como BigDecimal y el Service la recibe como Double (null = sin calificar)
    private Double calificacion(Inscripcion inscripcion) {
        return inscripcion.getCalificacionFinal() == null ? null : inscripcion.getCalificacionFinal().doubleValue();
    }
}