package app.utl.sistemaUTL.DOA;

import app.utl.sistemaUTL.db.ConexionMySQL;
import app.utl.sistemaUTL.Model.Carrera;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos de la tabla `carrera`.
 * Cada método llama a un procedimiento almacenado de MySQL (sp_carrera_*),
 * que es donde viven las validaciones (campus, modalidad y plan deben existir).
 *
 * Los errores de los procedimientos (SIGNAL) llegan como SQLException:
 *   getMessage()  -> texto para mostrar al usuario
 */
public class CarreraDOA {

    /** Devuelve las carreras activas, ordenadas por nombre. */
    public List<Carrera> listar() throws SQLException {
        List<Carrera> lista = new ArrayList<>();
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_carrera_listar()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                lista.add(armar(rs));
            }
        }
        return lista;
    }

    /** Busca una carrera por id. Devuelve null si no existe o está inactiva. */
    public Carrera obtener(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_carrera_obtener(?)}")) {
            cs.setInt(1, id);
            try (ResultSet rs = cs.executeQuery()) {
                // Si el procedimiento no regresa filas, la carrera no existe
                if (rs.next()) {
                    return armar(rs);
                }
            }
        }
        return null;
    }

    /** Inserta una carrera nueva y devuelve el id que MySQL le asignó. */
    public int crear(Carrera c) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_carrera_crear(?, ?, ?, ?, ?)}")) {
            cs.setString(1, c.getNombreCarrera());
            cs.setBigDecimal(2, c.getDuracionAnios());
            cs.setInt(3, c.getIdCampus());
            cs.setInt(4, c.getIdModalidad());
            asignarPlan(cs, 5, c.getIdPlanEstudio());
            // El procedimiento termina con un SELECT del id, por eso se usa
            // executeQuery y no execute
            try (ResultSet rs = cs.executeQuery()) {
                rs.next();
                return rs.getInt("id_carrera");
            }
        }
    }

    /** Cambia los datos de una carrera existente. */
    public void actualizar(Carrera c) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_carrera_actualizar(?, ?, ?, ?, ?, ?)}")) {
            cs.setInt(1, c.getIdCarrera());
            cs.setString(2, c.getNombreCarrera());
            cs.setBigDecimal(3, c.getDuracionAnios());
            cs.setInt(4, c.getIdCampus());
            cs.setInt(5, c.getIdModalidad());
            asignarPlan(cs, 6, c.getIdPlanEstudio());
            cs.execute();
        }
    }

    /** Borrado lógico: el procedimiento pone activo = 0, no elimina la fila. */
    public void eliminar(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_carrera_eliminar(?)}")) {
            cs.setInt(1, id);
            cs.execute();
        }
    }

    // El plan de estudio puede ser null: en ese caso se manda NULL a MySQL
    private void asignarPlan(CallableStatement cs, int posicion, Integer idPlan) throws SQLException {
        if (idPlan == null) {
            cs.setNull(posicion, Types.INTEGER);
        } else {
            cs.setInt(posicion, idPlan);
        }
    }

    // Convierte una fila del ResultSet en un objeto Carrera
    private Carrera armar(ResultSet rs) throws SQLException {
        int plan = rs.getInt("id_plan_estudio");
        Integer idPlan = rs.wasNull() ? null : plan; // getInt devuelve 0 si era NULL, por eso se revisa wasNull
        return new Carrera(
                rs.getInt("id_carrera"),
                rs.getString("nombre_carrera"),
                rs.getBigDecimal("duracion_anios"),
                rs.getInt("id_campus"),
                rs.getInt("id_modalidad"),
                idPlan);
    }
}