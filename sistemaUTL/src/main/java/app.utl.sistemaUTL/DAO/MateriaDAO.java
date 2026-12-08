package app.utl.sistemaUTL.DAO;

import app.utl.sistemaUTL.Model.Materia;
import app.utl.sistemaUTL.db.ConexionMySQL;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MateriaDAO {

    public void crear(Materia m) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_materia_crear(?, ?)}")) {
            cs.setString(1, m.getNombreMateria());
            cs.setString(2, m.getTipoMateria());
            cs.execute();
        }
    }

    public List<Materia> listar() throws SQLException {
        List<Materia> lista = new ArrayList<>();
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_materia_listar()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }
        return lista;
    }

    public Materia obtenerPorId(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_materia_obtener(?)}")) {
            cs.setInt(1, id);
            try (ResultSet rs = cs.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    public void actualizar(Materia m) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_materia_actualizar(?, ?, ?)}")) {
            cs.setInt(1, m.getIdMateria());
            cs.setString(2, m.getNombreMateria());
            cs.setString(3, m.getTipoMateria());
            cs.execute();
        }
    }

    public void eliminar(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_materia_eliminar(?)}")) {
            cs.setInt(1, id);
            cs.execute();
        }
    }

    private Materia mapear(ResultSet rs) throws SQLException {
        return new Materia(
                rs.getInt("id_materia"),
                rs.getString("nombre_materia"),
                rs.getString("tipo_materia")
        );
    }
}
