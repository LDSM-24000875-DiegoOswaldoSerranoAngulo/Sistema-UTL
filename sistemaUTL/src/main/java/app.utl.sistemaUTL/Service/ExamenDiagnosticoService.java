package app.utl.sistemaUTL.Service;

import app.utl.sistemaUTL.DAO.ExamenDiagnosticoDAO;
import app.utl.sistemaUTL.DAO.IOperacionesCrud;
import app.utl.sistemaUTL.Model.ExamenDiagnostico;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;

public class ExamenDiagnosticoService {
    private final IOperacionesCrud<ExamenDiagnostico> dao;

    public ExamenDiagnosticoService() {
        this.dao = new ExamenDiagnosticoDAO();
    }

    public ExamenDiagnosticoService(IOperacionesCrud<ExamenDiagnostico> dao) {
        this.dao = dao;
    }

    public int guardar(String fechaExamenStr, String horaInicioStr, String horaFinStr,
                       BigDecimal calificacion, int idAspirante, int idAula) throws Exception {
        if (idAspirante <= 0) throw new Exception("[Java] Debes seleccionar un aspirante válido.");
        validar(fechaExamenStr, horaInicioStr, horaFinStr, calificacion, idAula);

        ExamenDiagnostico examen = new ExamenDiagnostico(
                0, Date.valueOf(fechaExamenStr.trim()),
                Time.valueOf(LocalTime.parse(horaInicioStr.trim())),
                Time.valueOf(LocalTime.parse(horaFinStr.trim())),
                calificacion, idAspirante, idAula
        );
        return dao.crear(examen);
    }

    public List<ExamenDiagnostico> listar() throws Exception {
        return dao.listar();
    }

    public ExamenDiagnostico obtenerPorId(int id) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID del examen debe ser mayor a 0.");
        return dao.obtenerPorId(id);
    }

    public void actualizar(int id, String fechaExamenStr, String horaInicioStr, String horaFinStr,
                           BigDecimal calificacion, int idAula) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID del examen debe ser mayor a 0.");
        validar(fechaExamenStr, horaInicioStr, horaFinStr, calificacion, idAula);

        ExamenDiagnostico examen = new ExamenDiagnostico(
                id, Date.valueOf(fechaExamenStr.trim()),
                Time.valueOf(LocalTime.parse(horaInicioStr.trim())),
                Time.valueOf(LocalTime.parse(horaFinStr.trim())),
                calificacion, 0, idAula
        );
        dao.actualizar(examen);
    }

    public void eliminar(int id) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID del examen debe ser mayor a 0.");
        dao.eliminar(id);
    }

    private void validar(String fechaExamenStr, String horaInicioStr, String horaFinStr,
                         BigDecimal calificacion, int idAula) throws Exception {
        try {
            LocalDate.parse(fechaExamenStr.trim());
        } catch (DateTimeParseException | NullPointerException e) {
            throw new Exception("[Java] Formato de fecha inválido. Usa YYYY-MM-DD.");
        }
        LocalTime inicio, fin;
        try {
            inicio = LocalTime.parse(horaInicioStr.trim());
            fin = LocalTime.parse(horaFinStr.trim());
        } catch (DateTimeParseException | NullPointerException e) {
            throw new Exception("[Java] Formato de hora inválido. Usa HH:MM o HH:MM:SS.");
        }
        if (!fin.isAfter(inicio)) {
            throw new Exception("[Java] La hora de fin debe ser posterior a la hora de inicio.");
        }
        if (calificacion != null && (calificacion.compareTo(BigDecimal.ZERO) < 0 || calificacion.compareTo(new BigDecimal("100")) > 0)) {
            throw new Exception("[Java] La calificación debe estar entre 0 y 100.");
        }
        if (idAula <= 0) {
            throw new Exception("[Java] Debes seleccionar un aula válida.");
        }
    }
}