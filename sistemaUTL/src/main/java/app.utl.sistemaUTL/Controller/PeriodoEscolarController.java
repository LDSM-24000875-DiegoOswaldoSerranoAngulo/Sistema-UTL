package app.utl.sistemaUTL.Controller;

import app.utl.sistemaUTL.DAO.PeriodoEscolarDAO;
import app.utl.sistemaUTL.Model.PeriodoEscolar;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping(path = "api/v1/periodos")
public class PeriodoEscolarController {

    private final PeriodoEscolarDAO dao = new PeriodoEscolarDAO();

    @GetMapping("")
    public ResponseEntity<List<PeriodoEscolar>> getAll() throws SQLException {
        return ResponseEntity.status(HttpStatus.OK).body(dao.listar());
    }

    @PostMapping("")
    public ResponseEntity<PeriodoEscolar> create(@RequestBody PeriodoEscolar item) throws SQLException {
        dao.crear(item);
        return ResponseEntity.status(HttpStatus.CREATED).body(item);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PeriodoEscolar> update(@PathVariable int id, @RequestBody PeriodoEscolar item) throws SQLException {
        item.setIdPeriodo(id);
        dao.actualizar(item);
        return ResponseEntity.status(HttpStatus.OK).body(item);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) throws SQLException {
        dao.eliminar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
