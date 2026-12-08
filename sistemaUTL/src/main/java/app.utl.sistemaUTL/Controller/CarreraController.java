package app.utl.sistemaUTL.Controller;

import app.utl.sistemaUTL.Model.Carrera;
import app.utl.sistemaUTL.Service.CarreraService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "api/v1/carrera")
public class CarreraController {

    private final CarreraService service = new CarreraService();

    // GET api/v1/carrera -> lista las carreras activas
    @GetMapping("")
    public ResponseEntity<List<Carrera>> getAll() throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.listar());
    }

    // GET api/v1/carrera/3 -> una carrera por id
    @GetMapping("/{id}")
    public ResponseEntity<Carrera> getById(@PathVariable int id) throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.obtener(id));
    }

    // POST api/v1/carrera
    // body: {"nombreCarrera": "TSU en Desarrollo de Software", "duracionAnios": 2.0,
    //        "idCampus": 1, "idModalidad": 1, "idPlanEstudio": null}
    // idPlanEstudio es opcional
    @PostMapping("")
    public ResponseEntity<Map<String, String>> create(@RequestBody Carrera carrera) throws Exception {
        service.guardar(carrera.getNombreCarrera(), duracion(carrera), carrera.getIdCampus(),
                carrera.getIdModalidad(), carrera.getIdPlanEstudio());
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("mensaje", "Carrera creada correctamente."));
    }

    // PUT api/v1/carrera/3  con el mismo body del POST
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> update(@PathVariable int id, @RequestBody Carrera carrera) throws Exception {
        service.actualizar(id, carrera.getNombreCarrera(), duracion(carrera), carrera.getIdCampus(),
                carrera.getIdModalidad(), carrera.getIdPlanEstudio());
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("mensaje", "Carrera actualizada correctamente."));
    }

    // DELETE api/v1/carrera/3 -> borrado lógico (no deja si tiene aspirantes o grupos activos)
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable int id) throws Exception {
        service.eliminar(id);
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("mensaje", "Carrera eliminada correctamente."));
    }

    // El modelo guarda la duración como BigDecimal y el Service la recibe como double.
    // Si no la mandan, se pasa 0 y el Service responde que debe ser mayor a 0.
    private double duracion(Carrera carrera) {
        return carrera.getDuracionAnios() == null ? 0 : carrera.getDuracionAnios().doubleValue();
    }
}