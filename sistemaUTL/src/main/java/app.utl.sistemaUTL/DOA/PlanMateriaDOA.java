package app.utl.sistemaUTL.DOA;

import app.utl.sistemaUTL.db.ConexionMySQL;
import app.utl.sistemaUTL.Model.PlanMateria;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos de la tabla `plan_materia`.
 * Cada método llama a un procedimiento almacenado de MySQL (sp_plan_materia_*),
 * que es donde viven las validaciones (el plan y la materia deben existir).
 *
 * A diferencia de otras tablas, esta no tiene un id propio: la llave es
 * plan + materia, por eso casi todos los métodos reciben los dos ids.
 *
 * Los errores de los procedimientos (SIGNAL) llegan como SQLException:
 *   getMessage()  -> texto para mostrar al usuario
 */
public class PlanMateriaDOA {

    /** Devuelve todas las asignaciones activas, ordenadas por plan y cuatrimestre. */
    public List<PlanMateria> listar() throws SQLException {
        List<PlanMateria> lista = new ArrayList<>();
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_plan_materia_listar()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                lista.add(armar(rs));
            }
        }
        return lista;
    }

    /** Busca una asignación por plan y materia. Devuelve null si no existe. */
    public PlanMateria obtener(int idPlan, int idMateria) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_plan_materia_obtener(?, ?)}")) {
            cs.setInt(1, idPlan);
            cs.setInt(2, idMateria);
            try (ResultSet rs = cs.executeQuery()) {
                // Si el procedimiento no regresa filas, la asignación no existe
                if (rs.next()) {
                    return armar(rs);
                }
            }
        }
        return null;
    }

    /** Asigna una materia a un plan en un cuatrimestre. No devuelve id porque la tabla no tiene. */
    public void crear(PlanMateria pm) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_plan_materia_crear(?, ?, ?)}")) {
            cs.setInt(1, pm.getIdPlanEstudio());
            cs.setInt(2, pm.getIdMateria());
            cs.setInt(3, pm.getCuatrimestre());
            cs.execute();
        }
    }

    /** Cambia el cuatrimestre de una asignación existente (plan y materia no se pueden cambiar). */
    public void actualizar(PlanMateria pm) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_plan_materia_actualizar(?, ?, ?)}")) {
            cs.setInt(1, pm.getIdPlanEstudio());
            cs.setInt(2, pm.getIdMateria());
            cs.setInt(3, pm.getCuatrimestre());
            cs.execute();
        }
    }

    /** Quita la materia del plan. Aquí el borrado es físico: la tabla no tiene columna activo. */
    public void eliminar(int idPlan, int idMateria) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_plan_materia_eliminar(?, ?)}")) {
            cs.setInt(1, idPlan);
            cs.setInt(2, idMateria);
            cs.execute();
        }
    }

    // Convierte una fila del ResultSet (ya con los nombres del JOIN) en un PlanMateria
    private PlanMateria armar(ResultSet rs) throws SQLException {
        return new PlanMateria(
                rs.getInt("id_plan_estudio"),
                rs.getString("nombre_plan"),
                rs.getInt("id_materia"),
                rs.getString("nombre_materia"),
                rs.getInt("cuatrimestre"));
    }
}