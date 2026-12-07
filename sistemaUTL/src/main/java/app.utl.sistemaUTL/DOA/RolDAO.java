package app.utl.sistemaUTL.DOA;

import app.utl.sistemaUTL.db.ConexionMySQL;
import app.utl.sistemaUTL.Model.Rol;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos de la tabla `rol`.
 * Cada método llama a un procedimiento almacenado de MySQL (sp_rol_*),
 * que es donde viven las validaciones.
 *
 * Los errores de los procedimientos (SIGNAL) llegan como SQLException:
 *   getMessage()  -> texto para mostrar al usuario
 *   getSQLState() -> 45400 (dato inválido), 45404 (no existe), 45409 (duplicado)
 */
public class RolDAO {

    /** Devuelve los roles activos, ordenados por nombre. */
    public List<Rol> listar() throws SQLException {
        List<Rol> lista = new ArrayList<>();
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_rol_listar()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                lista.add(new Rol(rs.getInt("id_rol"), rs.getString("nombre_rol")));
            }
        }
        return lista;
    }

    /** Busca un rol por id. Devuelve null si no existe o está inactivo. */
    public Rol obtener(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_rol_obtener(?)}")) {
            cs.setInt(1, id);
            try (ResultSet rs = cs.executeQuery()) {
                // Si el procedimiento no regresa filas, el rol no existe
                if (rs.next()) {
                    return new Rol(rs.getInt("id_rol"), rs.getString("nombre_rol"));
                }
            }
        }
        return null;
    }

    /** Inserta un rol nuevo y devuelve el id que MySQL le asignó. */
    public int crear(Rol r) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_rol_crear(?)}")) {
            cs.setString(1, r.getNombreRol());
            // El procedimiento termina con un SELECT del id, por eso se usa
            // executeQuery y no execute
            try (ResultSet rs = cs.executeQuery()) {
                rs.next();
                return rs.getInt("id_rol");
            }
        }
    }

    /** Cambia el nombre de un rol existente. */
    public void actualizar(Rol r) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_rol_actualizar(?, ?)}")) {
            cs.setInt(1, r.getIdRol());
            cs.setString(2, r.getNombreRol());
            cs.execute();
        }
    }

    /** Borrado lógico: el procedimiento pone activo = 0, no elimina la fila. */
    public void eliminar(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_rol_desactivar(?)}")) {
            cs.setInt(1, id);
            cs.execute();
        }
    }
}