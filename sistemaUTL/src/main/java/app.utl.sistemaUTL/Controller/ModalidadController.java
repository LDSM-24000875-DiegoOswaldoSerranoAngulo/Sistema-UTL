package app.utl.sistemaUTL.Controller;

import app.utl.sistemaUTL.DAO.ModalidadDAO;
import app.utl.sistemaUTL.Model.Modalidad;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping(path = "api/v1/modalidades")
public class ModalidadController {

    private final ModalidadDAO dao = new ModalidadDAO();

    @GetMapping("")
    public ResponseEntity<List<Modalidad>> getAll() throws SQLException {
        return ResponseEntity.status(HttpStatus.OK).body(dao.listar());
    }
}