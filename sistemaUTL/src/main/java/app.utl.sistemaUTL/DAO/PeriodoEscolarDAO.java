package app.utl.sistemaUTL.DAO;

import app.utl.sistemaUTL.Model.PeriodoEscolar;
import app.utl.sistemaUTL.db.ConexionMySQL;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PeriodoEscolarDAO {

    public void crear(PeriodoEscolar p) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_periodo_crear(?, ?, ?)}")) {
            cs.setString(1, p.getNombrePeriodo());
            cs.setDate(2, p.getFechaInicio());
            cs.setDate(3, p.getFechaFin());
            cs.execute();
        }
    }

    public List<PeriodoEscolar> listar() throws SQLException {
        List<PeriodoEscolar> lista = new ArrayList<>();
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_periodo_listar()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }
        return lista;
    }

    public PeriodoEscolar obtenerPorId(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_periodo_obtener(?)}")) {
            cs.setInt(1, id);
            try (ResultSet rs = cs.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    public void actualizar(PeriodoEscolar p) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_periodo_actualizar(?, ?, ?, ?)}")) {
            cs.setInt(1, p.getIdPeriodo());
            cs.setString(2, p.getNombrePeriodo());
            cs.setDate(3, p.getFechaInicio());
            cs.setDate(4, p.getFechaFin());
            cs.execute();
        }
    }

    public void eliminar(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_periodo_eliminar(?)}")) {
            cs.setInt(1, id);
            cs.execute();
        }
    }

    private PeriodoEscolar mapear(ResultSet rs) throws SQLException {
        return new PeriodoEscolar(
                rs.getInt("id_periodo"),
                rs.getString("nombre_periodo"),
                rs.getDate("fecha_inicio"),
                rs.getDate("fecha_fin")
        );
    }
}
