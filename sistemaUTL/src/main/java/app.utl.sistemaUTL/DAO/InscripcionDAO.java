package app.utl.sistemaUTL.DAO;

import app.utl.sistemaUTL.Model.Inscripcion;
import app.utl.sistemaUTL.db.ConexionMySQL;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos de la tabla `inscripcion`.
 * Cada método llama a un procedimiento almacenado de MySQL (sp_inscripcion_*),
 * que es donde viven las validaciones (alumno activo, clase activa, misma
 * carrera, que no esté repetida).
 *
 * Esta tabla no usa IOperacionesCrud porque esa interfaz trabaja con UN solo
 * id (obtenerPorId(int), eliminar(int)) y la llave de inscripcion es
 * alumno + clase, igual que pasa con plan_materia. Por eso tampoco devuelve un id al crear.
 *
 * Los errores de los procedimientos (SIGNAL) llegan como SQLException:
 *   getMessage()  -> texto para mostrar al usuario
 */
public class InscripcionDAO {

    /** Devuelve las inscripciones activas, ordenadas por grupo, materia y alumno. */
    public List<Inscripcion> listar() throws SQLException {
        List<Inscripcion> lista = new ArrayList<>();
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_inscripcion_listar()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }
        return lista;
    }

    /** Busca una inscripción por alumno y clase. Devuelve null si no existe. */
    public Inscripcion obtener(int idAlumno, int idClase) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_inscripcion_obtener(?, ?)}")) {
            cs.setInt(1, idAlumno);
            cs.setInt(2, idClase);
            try (ResultSet rs = cs.executeQuery()) {
                // Si el procedimiento no regresa filas, la inscripción no existe
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    /** Inscribe a un alumno en una clase. La calificación puede ir en null. */
    public void crear(Inscripcion i) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_inscripcion_crear(?, ?, ?)}")) {
            cs.setInt(1, i.getIdAlumno());
            cs.setInt(2, i.getIdClase());
            asignarCalificacion(cs, 3, i);
            cs.execute();
        }
    }

    /** Cambia la calificación final de una inscripción (alumno y clase no se pueden cambiar). */
    public void actualizar(Inscripcion i) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_inscripcion_actualizar(?, ?, ?)}")) {
            cs.setInt(1, i.getIdAlumno());
            cs.setInt(2, i.getIdClase());
            asignarCalificacion(cs, 3, i);
            cs.execute();
        }
    }

    /** Quita la inscripción. Aquí el borrado es físico: la tabla no tiene columna activo. */
    public void eliminar(int idAlumno, int idClase) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_inscripcion_eliminar(?, ?)}")) {
            cs.setInt(1, idAlumno);
            cs.setInt(2, idClase);
            cs.execute();
        }
    }

    // La calificación puede ser null: en ese caso se manda NULL a MySQL
    private void asignarCalificacion(CallableStatement cs, int posicion, Inscripcion i) throws SQLException {
        if (i.getCalificacionFinal() == null) {
            cs.setNull(posicion, Types.DECIMAL);
        } else {
            cs.setBigDecimal(posicion, i.getCalificacionFinal());
        }
    }

    // Convierte una fila del ResultSet (ya con los nombres del JOIN) en una Inscripcion
    private Inscripcion mapear(ResultSet rs) throws SQLException {
        int aprobadoInt = rs.getInt("aprobado");
        Boolean aprobado = rs.wasNull() ? null : (aprobadoInt == 1); // null mientras no haya calificación
        return new Inscripcion(
                rs.getInt("id_alumno"),
                rs.getString("matricula"),
                rs.getString("nombre_alumno"),
                rs.getInt("id_clase"),
                rs.getString("nombre_materia"),
                rs.getString("nombre_grupo"),
                rs.getBigDecimal("calificacion_final"),
                aprobado);
    }
}