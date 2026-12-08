package app.utl.sistemaUTL.Controller;

import app.utl.sistemaUTL.Model.PlanMateria;
import app.utl.sistemaUTL.Service.PlanMateriaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

// plan_materia no tiene un id propio: la llave es plan + materia,
// por eso las rutas que apuntan a un registro llevan los dos ids.
@RestController
@RequestMapping(path = "api/v1/plan-materia")
public class PlanMateriaController {

    private final PlanMateriaService service = new PlanMateriaService();

    // GET api/v1/plan-materia -> lista todas las asignaciones
    @GetMapping("")
    public ResponseEntity<List<PlanMateria>> getAll() throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.listar());
    }

    // GET api/v1/plan-materia/1/5 -> la materia 5 dentro del plan 1
    @GetMapping("/{idPlan}/{idMateria}")
    public ResponseEntity<PlanMateria> getByIds(@PathVariable int idPlan, @PathVariable int idMateria) throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.obtener(idPlan, idMateria));
    }

    // POST api/v1/plan-materia  con body {"idPlanEstudio": 1, "idMateria": 5, "cuatrimestre": 3}
    @PostMapping("")
    public ResponseEntity<Map<String, String>> create(@RequestBody PlanMateria pm) throws Exception {
        service.guardar(pm.getIdPlanEstudio(), pm.getIdMateria(), pm.getCuatrimestre());
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("mensaje", "Materia asignada al plan correctamente."));
    }

    // PUT api/v1/plan-materia/1/5  con body {"cuatrimestre": 4}  (solo se puede cambiar el cuatrimestre)
    @PutMapping("/{idPlan}/{idMateria}")
    public ResponseEntity<Map<String, String>> update(@PathVariable int idPlan, @PathVariable int idMateria,
                                                      @RequestBody PlanMateria pm) throws Exception {
        service.actualizar(idPlan, idMateria, pm.getCuatrimestre());
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("mensaje", "Cuatrimestre actualizado correctamente."));
    }

    // DELETE api/v1/plan-materia/1/5 -> quita la materia del plan (borrado físico)
    @DeleteMapping("/{idPlan}/{idMateria}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable int idPlan, @PathVariable int idMateria) throws Exception {
        service.eliminar(idPlan, idMateria);
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("mensaje", "Materia quitada del plan correctamente."));
    }
}