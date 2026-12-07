package app.utl.sistemaUTL.DAO;

import app.utl.sistemaUTL.db.ConexionMySQL;
import app.utl.sistemaUTL.Model.Aula;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos de la tabla `aula`.
 * Cada método llama a un procedimiento almacenado de MySQL (sp_aula_*),
 * que es donde viven las validaciones (incluida la de que el edificio exista).
 *
 * Los errores de los procedimientos (SIGNAL) llegan como SQLException:
 *   getMessage()  -> texto para mostrar al usuario
 */
public class AulaDAO {

    /** Devuelve las aulas activas, ordenadas por edificio y número. */
    public List<Aula> listar() throws SQLException {
        List<Aula> lista = new ArrayList<>();
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_aula_listar()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                lista.add(new Aula(
                        rs.getInt("id_aula"),
                        rs.getString("numero_aula"),
                        rs.getString("tipo_aula"),
                        rs.getInt("id_edificio")));
            }
        }
        return lista;
    }

    /** Busca un aula por id. Devuelve null si no existe o está inactiva. */
    public Aula obtener(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_aula_obtener(?)}")) {
            cs.setInt(1, id);
            try (ResultSet rs = cs.executeQuery()) {
                // Si el procedimiento no regresa filas, el aula no existe
                if (rs.next()) {
                    return new Aula(
                            rs.getInt("id_aula"),
                            rs.getString("numero_aula"),
                            rs.getString("tipo_aula"),
                            rs.getInt("id_edificio"));
                }
            }
        }
        return null;
    }

    /** Inserta un aula nueva y devuelve el id que MySQL le asignó. */
    public int crear(Aula a) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_aula_crear(?, ?, ?)}")) {
            cs.setString(1, a.getNumeroAula());
            cs.setString(2, a.getTipoAula()); // si es null, MySQL recibe NULL
            cs.setInt(3, a.getIdEdificio());
            // El procedimiento termina con un SELECT del id, por eso se usa
            // executeQuery y no execute
            try (ResultSet rs = cs.executeQuery()) {
                rs.next();
                return rs.getInt("id_aula");
            }
        }
    }

    /** Cambia número, tipo y edificio de un aula existente. */
    public void actualizar(Aula a) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_aula_actualizar(?, ?, ?, ?)}")) {
            cs.setInt(1, a.getIdAula());
            cs.setString(2, a.getNumeroAula());
            cs.setString(3, a.getTipoAula());
            cs.setInt(4, a.getIdEdificio());
            cs.execute();
        }
    }

    /** Borrado lógico: el procedimiento pone activo = 0, no elimina la fila. */
    public void eliminar(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_aula_eliminar(?)}")) {
            cs.setInt(1, id);
            cs.execute();
        }
    }
}