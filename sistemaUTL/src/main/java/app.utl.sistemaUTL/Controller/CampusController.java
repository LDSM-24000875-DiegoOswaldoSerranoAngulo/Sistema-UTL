package app.utl.sistemaUTL.Controller;


import app.utl.sistemaUTL.DAO.CampusDAO;
import app.utl.sistemaUTL.Model.Campus;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping(path = "api/v1/campus")
public class CampusController {

    private final CampusDAO dao = new CampusDAO();

    @GetMapping("")
    public ResponseEntity<List<Campus>> getAll() throws SQLException {
        return ResponseEntity.status(HttpStatus.OK).body(dao.listar());
    }
}