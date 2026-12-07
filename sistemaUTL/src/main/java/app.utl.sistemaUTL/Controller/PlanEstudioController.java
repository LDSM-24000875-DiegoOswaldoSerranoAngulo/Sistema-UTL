package app.utl.sistemaUTL.Controller;

import app.utl.sistemaUTL.DAO.PlanEstudioDAO;
import app.utl.sistemaUTL.Model.PlanEstudio;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping(path = "api/v1/planes-estudio")
public class PlanEstudioController {

    private final PlanEstudioDAO dao = new PlanEstudioDAO();

    @GetMapping("")
    public ResponseEntity<List<PlanEstudio>> getAll() throws SQLException {
        return ResponseEntity.status(HttpStatus.OK).body(dao.listar());
    }

    @PostMapping("")
    public ResponseEntity<PlanEstudio> create(@RequestBody PlanEstudio item) throws SQLException {
        dao.crear(item);
        return ResponseEntity.status(HttpStatus.CREATED).body(item);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PlanEstudio> update(@PathVariable int id, @RequestBody PlanEstudio item) throws SQLException {
        item.setIdPlanEstudio(id);
        dao.actualizar(item);
        return ResponseEntity.status(HttpStatus.OK).body(item);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) throws SQLException {
        dao.eliminar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}