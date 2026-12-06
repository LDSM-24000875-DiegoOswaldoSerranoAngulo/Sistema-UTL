package app.utl.sistemaUTL.DOA;

import app.utl.sistemaUTL.db.ConexionMySQL;
import app.utl.sistemaUTL.Model.Edificio;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos de la tabla `edificio`.
 * Cada método llama a un procedimiento almacenado de MySQL (sp_edificio_*),
 * que es donde viven las validaciones (incluida la de que el campus exista).
 *
 * Los errores de los procedimientos (SIGNAL) llegan como SQLException:
 *   getMessage()  -> texto para mostrar al usuario
 */
public class EdificioDOA {

    /** Devuelve los edificios activos, ordenados por campus y nombre. */
    public List<Edificio> listar() throws SQLException {
        List<Edificio> lista = new ArrayList<>();
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_edificio_listar()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                lista.add(new Edificio(
                        rs.getInt("id_edificio"),
                        rs.getString("nombre"),
                        rs.getString("tipo_edificio"),
                        rs.getInt("id_campus")));
            }
        }
        return lista;
    }

    /** Busca un edificio por id. Devuelve null si no existe o está inactivo. */
    public Edificio obtener(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_edificio_obtener(?)}")) {
            cs.setInt(1, id);
            try (ResultSet rs = cs.executeQuery()) {
                // Si el procedimiento no regresa filas, el edificio no existe
                if (rs.next()) {
                    return new Edificio(
                            rs.getInt("id_edificio"),
                            rs.getString("nombre"),
                            rs.getString("tipo_edificio"),
                            rs.getInt("id_campus"));
                }
            }
        }
        return null;
    }

    /** Inserta un edificio nuevo y devuelve el id que MySQL le asignó. */
    public int crear(Edificio e) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_edificio_crear(?, ?, ?)}")) {
            cs.setString(1, e.getNombre());
            cs.setString(2, e.getTipoEdificio()); // si es null, MySQL recibe NULL
            cs.setInt(3, e.getIdCampus());
            // El procedimiento termina con un SELECT del id, por eso se usa
            // executeQuery y no execute
            try (ResultSet rs = cs.executeQuery()) {
                rs.next();
                return rs.getInt("id_edificio");
            }
        }
    }

    /** Cambia nombre, tipo y campus de un edificio existente. */
    public void actualizar(Edificio e) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_edificio_actualizar(?, ?, ?, ?)}")) {
            cs.setInt(1, e.getIdEdificio());
            cs.setString(2, e.getNombre());
            cs.setString(3, e.getTipoEdificio());
            cs.setInt(4, e.getIdCampus());
            cs.execute();
        }
    }

    /** Borrado lógico: el procedimiento pone activo = 0, no elimina la fila. */
    public void eliminar(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_edificio_eliminar(?)}")) {
            cs.setInt(1, id);
            cs.execute();
        }
    }
}