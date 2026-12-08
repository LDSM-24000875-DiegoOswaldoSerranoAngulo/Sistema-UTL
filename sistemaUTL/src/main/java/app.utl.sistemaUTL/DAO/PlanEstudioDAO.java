package app.utl.sistemaUTL.DAO;

import app.utl.sistemaUTL.Model.PlanEstudio;
import app.utl.sistemaUTL.db.ConexionMySQL;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlanEstudioDAO {

    public void crear(PlanEstudio pe) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_plan_crear(?, ?)}")) {
            cs.setString(1, pe.getNombrePlan());
            cs.setInt(2, pe.getAnio());
            cs.execute();
        }
    }

    public List<PlanEstudio> listar() throws SQLException {
        List<PlanEstudio> lista = new ArrayList<>();
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_plan_listar()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }
        return lista;
    }

    public PlanEstudio obtenerPorId(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_plan_obtener(?)}")) {
            cs.setInt(1, id);
            try (ResultSet rs = cs.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    public void actualizar(PlanEstudio pe) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_plan_actualizar(?, ?, ?)}")) {
            cs.setInt(1, pe.getIdPlanEstudio());
            cs.setString(2, pe.getNombrePlan());
            cs.setInt(3, pe.getAnio());
            cs.execute();
        }
    }

    public void eliminar(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_plan_eliminar(?)}")) {
            cs.setInt(1, id);
            cs.execute();
        }
    }

    private PlanEstudio mapear(ResultSet rs) throws SQLException {
        return new PlanEstudio(
                rs.getInt("id_plan_estudio"),
                rs.getString("nombre_plan"),
                rs.getInt("anio")
        );
    }
}
