package app.utl.sistemaUTL.DAO;

import app.utl.sistemaUTL.db.ConexionMySQL;
import app.utl.sistemaUTL.Model.GuiaEstudio;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos de la tabla `guia_estudio`.
 * Cada método llama a un procedimiento almacenado de MySQL (sp_guia_*),
 * que es donde viven las validaciones.
 *
 * Los errores de los procedimientos (SIGNAL) llegan como SQLException:
 *   getMessage()  -> texto para mostrar al usuario
 */
public class GuiaEstudioDAO {

    /** Devuelve las guías activas, ordenadas por área y tema. */
    public List<GuiaEstudio> listar() throws SQLException {
        List<GuiaEstudio> lista = new ArrayList<>();
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_guia_listar()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                lista.add(new GuiaEstudio(
                        rs.getInt("id_guia_estudio"),
                        rs.getString("area"),
                        rs.getString("tema")));
            }
        }
        return lista;
    }

    /** Busca una guía por id. Devuelve null si no existe o está inactiva. */
    public GuiaEstudio obtener(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_guia_obtener(?)}")) {
            cs.setInt(1, id);
            try (ResultSet rs = cs.executeQuery()) {
                // Si el procedimiento no regresa filas, la guía no existe
                if (rs.next()) {
                    return new GuiaEstudio(
                            rs.getInt("id_guia_estudio"),
                            rs.getString("area"),
                            rs.getString("tema"));
                }
            }
        }
        return null;
    }

    /** Inserta una guía nueva y devuelve el id que MySQL le asignó. */
    public int crear(GuiaEstudio g) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_guia_crear(?, ?)}")) {
            cs.setString(1, g.getArea());
            cs.setString(2, g.getTema());
            // El procedimiento termina con un SELECT del id, por eso se usa
            // executeQuery y no execute
            try (ResultSet rs = cs.executeQuery()) {
                rs.next();
                return rs.getInt("id_guia_estudio");
            }
        }
    }

    /** Cambia el área y el tema de una guía existente. */
    public void actualizar(GuiaEstudio g) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_guia_actualizar(?, ?, ?)}")) {
            cs.setInt(1, g.getIdGuiaEstudio());
            cs.setString(2, g.getArea());
            cs.setString(3, g.getTema());
            cs.execute();
        }
    }

    /** Borrado lógico: el procedimiento pone activo = 0, no elimina la fila. */
    public void eliminar(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_guia_eliminar(?)}")) {
            cs.setInt(1, id);
            cs.execute();
        }
    }
}