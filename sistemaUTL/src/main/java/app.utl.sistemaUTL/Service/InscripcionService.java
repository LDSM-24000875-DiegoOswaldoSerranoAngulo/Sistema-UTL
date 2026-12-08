package app.utl.sistemaUTL.Service;

import app.utl.sistemaUTL.DAO.InscripcionDAO;
import app.utl.sistemaUTL.Model.Inscripcion;

import java.math.BigDecimal;
import java.util.List;

/**
 * Reglas de la aplicación para `inscripcion`.
 * Valida lo básico en Java antes de ir a MySQL (respuesta más rápida);
 * el procedimiento vuelve a validar y además revisa que el alumno y la clase
 * existan y estén activos, que sean de la misma carrera y que no esté repetida.
 */
public class InscripcionService {
    private final InscripcionDAO dao = new InscripcionDAO();

    /** Inscribe a un alumno en una clase. La calificación puede ser null (aún sin calificar). */
    public void guardar(int idAlumno, int idClase, Double calificacionFinal) throws Exception {
        validarIds(idAlumno, idClase);
        validarCalificacion(calificacionFinal);
        dao.crear(new Inscripcion(idAlumno, idClase, aBigDecimal(calificacionFinal)));
    }

    public List<Inscripcion> listar() throws Exception { return dao.listar(); }

    /** Busca una inscripción por alumno y clase; lanza error si no existe. */
    public Inscripcion obtener(int idAlumno, int idClase) throws Exception {
        validarIds(idAlumno, idClase);
        Inscripcion inscripcion = dao.obtener(idAlumno, idClase);
        if (inscripcion == null) throw new Exception("La inscripción no existe.");
        return inscripcion;
    }

    /** Captura o cambia la calificación final. Con null se borra la calificación. */
    public void actualizar(int idAlumno, int idClase, Double calificacionFinal) throws Exception {
        validarIds(idAlumno, idClase);
        validarCalificacion(calificacionFinal);
        dao.actualizar(new Inscripcion(idAlumno, idClase, aBigDecimal(calificacionFinal)));
    }

    /** Quita la inscripción (borrado físico; no deja si ya tiene calificación). */
    public void eliminar(int idAlumno, int idClase) throws Exception {
        validarIds(idAlumno, idClase);
        dao.eliminar(idAlumno, idClase);
    }

    /**
     * Validaciones en Java. El prefijo "[Java]" en los mensajes indica
     * que el error salió de aquí y no de MySQL.
     */
    private void validarIds(int idAlumno, int idClase) throws Exception {
        if (idAlumno <= 0) throw new Exception("[Java] Debes seleccionar un alumno válido.");
        if (idClase <= 0) throw new Exception("[Java] Debes seleccionar una clase válida.");
    }

    // La calificación es opcional; si viene, debe estar entre 0 y 100 y tener máximo 2 decimales
    private void validarCalificacion(Double calificacion) throws Exception {
        if (calificacion == null) return;
        if (calificacion < 0 || calificacion > 100) throw new Exception("[Java] La calificación debe estar entre 0 y 100.");
        if (BigDecimal.valueOf(calificacion).stripTrailingZeros().scale() > 2) throw new Exception("[Java] La calificación solo puede tener hasta 2 decimales.");
    }

    // BigDecimal.valueOf evita errores de redondeo de double (85.5 queda como 85.5)
    private BigDecimal aBigDecimal(Double calificacion) {
        return calificacion == null ? null : BigDecimal.valueOf(calificacion);
    }
}