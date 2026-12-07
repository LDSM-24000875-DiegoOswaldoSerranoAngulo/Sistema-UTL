package app.utl.sistemaUTL.Service;

import app.utl.sistemaUTL.DAO.CursoAdmisionDAO;
import app.utl.sistemaUTL.DAO.IOperacionesCrud;
import app.utl.sistemaUTL.Model.CursoAdmision;

import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class CursoAdmisionService {
    private final IOperacionesCrud<CursoAdmision> dao;

    public CursoAdmisionService() {
        this.dao = new CursoAdmisionDAO();
    }

    public CursoAdmisionService(IOperacionesCrud<CursoAdmision> dao) {
        this.dao = dao;
    }

    public int guardar(String tipoCurso, String fechaInicioStr, String fechaFinStr,
                       int idMateria, int idProfesor, int idAula, int idPeriodo) throws Exception {
        validar(tipoCurso, fechaInicioStr, fechaFinStr, idMateria, idProfesor, idAula, idPeriodo);
        CursoAdmision curso = new CursoAdmision(
                0, tipoCurso.trim(), Date.valueOf(fechaInicioStr.trim()), Date.valueOf(fechaFinStr.trim()),
                idMateria, idProfesor, idAula, idPeriodo
        );
        return dao.crear(curso);
    }

    public List<CursoAdmision> listar() throws Exception {
        return dao.listar();
    }

    public CursoAdmision obtenerPorId(int id) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID del curso de admisión debe ser mayor a 0.");
        return dao.obtenerPorId(id);
    }

    public void actualizar(int id, String tipoCurso, String fechaInicioStr, String fechaFinStr,
                           int idMateria, int idProfesor, int idAula, int idPeriodo) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID del curso de admisión debe ser mayor a 0.");
        validar(tipoCurso, fechaInicioStr, fechaFinStr, idMateria, idProfesor, idAula, idPeriodo);
        CursoAdmision curso = new CursoAdmision(
                id, tipoCurso.trim(), Date.valueOf(fechaInicioStr.trim()), Date.valueOf(fechaFinStr.trim()),
                idMateria, idProfesor, idAula, idPeriodo
        );
        dao.actualizar(curso);
    }

    public void eliminar(int id) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID del curso de admisión debe ser mayor a 0.");
        dao.eliminar(id);
    }

    private void validar(String tipoCurso, String fechaInicioStr, String fechaFinStr,
                         int idMateria, int idProfesor, int idAula, int idPeriodo) throws Exception {
        if (tipoCurso == null || (!tipoCurso.trim().equals("Propedeutico") && !tipoCurso.trim().equals("Nivelacion"))) {
            throw new Exception("[Java] El tipo de curso debe ser Propedeutico o Nivelacion.");
        }
        LocalDate inicio, fin;
        try {
            inicio = LocalDate.parse(fechaInicioStr.trim());
            fin = LocalDate.parse(fechaFinStr.trim());
        } catch (DateTimeParseException | NullPointerException e) {
            throw new Exception("[Java] Formato de fecha inválido. Usa YYYY-MM-DD.");
        }
        if (fin.isBefore(inicio)) {
            throw new Exception("[Java] La fecha de fin no puede ser anterior a la fecha de inicio.");
        }
        if (idMateria <= 0 || idProfesor <= 0 || idAula <= 0 || idPeriodo <= 0) {
            throw new Exception("[Java] Debes seleccionar materia, profesor, aula y periodo válidos.");
        }
    }
}