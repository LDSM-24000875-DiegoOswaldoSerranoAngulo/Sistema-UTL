package app.utl.sistemaUTL.Controller;

import app.utl.sistemaUTL.Model.HorarioClase;
import app.utl.sistemaUTL.Service.HorarioClaseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "api/v1/horario-clase")
public class HorarioClaseController {

    private final HorarioClaseService service = new HorarioClaseService();

    @GetMapping("")
    public ResponseEntity<List<HorarioClase>> getAll() throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<HorarioClase> getById(@PathVariable int id) throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.obtenerPorId(id));
    }

    @PostMapping("")
    public ResponseEntity<Map<String, Object>> create(@RequestBody HorarioClase horario) throws Exception {
        String inicio = horario.getHoraInicio() != null ? horario.getHoraInicio().toString() : null;
        String fin = horario.getHoraFin() != null ? horario.getHoraFin().toString() : null;
        int id = service.guardar(horario.getIdClase(), horario.getIdAula(), horario.getDiaSemana(), inicio, fin);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("mensaje", "Horario de clase creado correctamente.", "id", id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> update(@PathVariable int id, @RequestBody HorarioClase horario) throws Exception {
        String inicio = horario.getHoraInicio() != null ? horario.getHoraInicio().toString() : null;
        String fin = horario.getHoraFin() != null ? horario.getHoraFin().toString() : null;
        service.actualizar(id, horario.getIdClase(), horario.getIdAula(), horario.getDiaSemana(), inicio, fin);
        return ResponseEntity.status(HttpStatus.OK)
                .body(Map.of("mensaje", "Horario de clase actualizado correctamente."));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable int id) throws Exception {
        service.eliminar(id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(Map.of("mensaje", "Horario de clase eliminado correctamente."));
    }
}