package app.utl.sistemaUTL.Controller;

import app.utl.sistemaUTL.Model.Pago;
import app.utl.sistemaUTL.Service.PagoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "api/v1/pago")
public class PagoController {

    private final PagoService service = new PagoService();

    @GetMapping("")
    public ResponseEntity<List<Pago>> getAll() throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pago> getById(@PathVariable int id) throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.obtenerPorId(id));
    }

    @PostMapping("")
    public ResponseEntity<Map<String, Object>> create(@RequestBody Pago pago) throws Exception {
        String fechaPago = pago.getFechaPago() != null ? pago.getFechaPago().toString() : null;
        int id = service.guardar(pago.getTipoPago(), pago.getMonto(), pago.getReferenciaBancaria(),
                pago.getEstatus(), fechaPago, pago.getIdAspirante(),
                pago.getIdGuiaEstudio(), pago.getIdCursoAdmision());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("mensaje", "Pago registrado correctamente.", "id", id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> updateEstatus(@PathVariable int id, @RequestBody Pago pago) throws Exception {
        String fechaPago = pago.getFechaPago() != null ? pago.getFechaPago().toString() : null;
        service.actualizarEstatus(id, pago.getEstatus(), fechaPago);
        return ResponseEntity.status(HttpStatus.OK)
                .body(Map.of("mensaje", "Estatus del pago actualizado correctamente."));
    }
}