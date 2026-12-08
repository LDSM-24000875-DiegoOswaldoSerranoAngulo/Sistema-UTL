package app.utl.sistemaUTL.Controller;

import app.utl.sistemaUTL.Model.Rol;
import app.utl.sistemaUTL.Service.RolService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "api/v1/rol")
public class RolController {

    private final RolService service = new RolService();

    // GET api/v1/rol -> lista los roles activos
    @GetMapping("")
    public ResponseEntity<List<Rol>> getAll() throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.listar());
    }

    // GET api/v1/rol/3 -> un rol por id
    @GetMapping("/{id}")
    public ResponseEntity<Rol> getById(@PathVariable int id) throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.obtener(id));
    }

    // POST api/v1/rol  con body {"nombreRol": "Coordinador"}
    @PostMapping("")
    public ResponseEntity<Map<String, String>> create(@RequestBody Rol rol) throws Exception {
        service.guardar(rol.getNombreRol());
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("mensaje", "Rol creado correctamente."));
    }

    // PUT api/v1/rol/3  con body {"nombreRol": "Coordinador academico"}
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> update(@PathVariable int id, @RequestBody Rol rol) throws Exception {
        service.actualizar(id, rol.getNombreRol());
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("mensaje", "Rol actualizado correctamente."));
    }

    // DELETE api/v1/rol/3 -> borrado lógico
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable int id) throws Exception {
        service.eliminar(id);
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("mensaje", "Rol eliminado correctamente."));
    }
}