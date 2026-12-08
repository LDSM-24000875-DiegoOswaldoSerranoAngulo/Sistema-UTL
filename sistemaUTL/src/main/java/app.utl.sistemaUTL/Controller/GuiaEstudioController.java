package app.utl.sistemaUTL.Controller;

import app.utl.sistemaUTL.Model.GuiaEstudio;
import app.utl.sistemaUTL.Service.GuiaEstudioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "api/v1/guia-estudio")
public class GuiaEstudioController {

    private final GuiaEstudioService service = new GuiaEstudioService();

    // GET api/v1/guia-estudio -> lista las guías activas
    @GetMapping("")
    public ResponseEntity<List<GuiaEstudio>> getAll() throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.listar());
    }

    // GET api/v1/guia-estudio/3 -> una guía por id
    @GetMapping("/{id}")
    public ResponseEntity<GuiaEstudio> getById(@PathVariable int id) throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.obtener(id));
    }

    // POST api/v1/guia-estudio  con body {"area": "Matematicas", "tema": "Ecuaciones de primer grado"}
    @PostMapping("")
    public ResponseEntity<Map<String, String>> create(@RequestBody GuiaEstudio guia) throws Exception {
        service.guardar(guia.getArea(), guia.getTema());
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("mensaje", "Guía de estudio creada correctamente."));
    }

    // PUT api/v1/guia-estudio/3  con body {"area": "...", "tema": "..."}
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> update(@PathVariable int id, @RequestBody GuiaEstudio guia) throws Exception {
        service.actualizar(id, guia.getArea(), guia.getTema());
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("mensaje", "Guía de estudio actualizada correctamente."));
    }

    // DELETE api/v1/guia-estudio/3 -> borrado lógico
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable int id) throws Exception {
        service.eliminar(id);
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("mensaje", "Guía de estudio eliminada correctamente."));
    }
}