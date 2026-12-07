package app.utl.sistemaUTL.Controller;

import app.utl.sistemaUTL.DAO.MateriaDAO;
import app.utl.sistemaUTL.Model.Materia;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping(path = "api/v1/materias")
public class MateriaController {

    private final MateriaDAO dao = new MateriaDAO();

    @GetMapping("")
    public ResponseEntity<List<Materia>> getAll() throws SQLException {
        return ResponseEntity.status(HttpStatus.OK).body(dao.listar());
    }

    @PostMapping("")
    public ResponseEntity<Materia> create(@RequestBody Materia item) throws SQLException {
        dao.crear(item);
        return ResponseEntity.status(HttpStatus.CREATED).body(item);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Materia> update(@PathVariable int id, @RequestBody Materia item) throws SQLException {
        item.setIdMateria(id);
        dao.actualizar(item);
        return ResponseEntity.status(HttpStatus.OK).body(item);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) throws SQLException {
        dao.eliminar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}