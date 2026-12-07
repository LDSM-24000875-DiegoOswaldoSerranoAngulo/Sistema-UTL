package app.utl.sistemaUTL.DAO;

import app.utl.sistemaUTL.Model.ExamenDiagnostico;
import app.utl.sistemaUTL.db.ConexionMySQL;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ExamenDiagnosticoDAO implements IOperacionesCrud<ExamenDiagnostico> {

    @Override
    public int crear(ExamenDiagnostico e) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_examen_diagnostico_crear(?, ?, ?, ?, ?, ?)}")) {
            cs.setDate(1, e.getFechaExamen());
            cs.setTime(2, e.getHoraInicio());
            cs.setTime(3, e.getHoraFin());
            cs.setBigDecimal(4, e.getCalificacion());
            cs.setInt(5, e.getIdAspirante());
            cs.setInt(6, e.getIdAula());

            try (ResultSet rs = cs.executeQuery()) {
                return rs.next() ? rs.getInt("id_diagnostico") : 0;
            }
        }
    }

    @Override
    public List<ExamenDiagnostico> listar() throws SQLException {
        List<ExamenDiagnostico> lista = new ArrayList<>();
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_examen_diagnostico_listar()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }
        return lista;
    }

    @Override
    public ExamenDiagnostico obtenerPorId(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_examen_diagnostico_obtener(?)}")) {
            cs.setInt(1, id);
            try (ResultSet rs = cs.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    @Override
    public void actualizar(ExamenDiagnostico e) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_examen_diagnostico_actualizar(?, ?, ?, ?, ?, ?)}")) {
            cs.setInt(1, e.getIdDiagnostico());
            cs.setDate(2, e.getFechaExamen());
            cs.setTime(3, e.getHoraInicio());
            cs.setTime(4, e.getHoraFin());
            cs.setBigDecimal(5, e.getCalificacion());
            cs.setInt(6, e.getIdAula());
            cs.execute();
        }
    }

    @Override
    public void eliminar(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_examen_diagnostico_eliminar(?)}")) {
            cs.setInt(1, id);
            cs.execute();
        }
    }

    private ExamenDiagnostico mapear(ResultSet rs) throws SQLException {
        return new ExamenDiagnostico(
                rs.getInt("id_diagnostico"),
                rs.getDate("fecha_examen"),
                rs.getTime("hora_inicio"),
                rs.getTime("hora_fin"),
                rs.getBigDecimal("calificacion"),
                rs.getInt("id_aspirante"),
                rs.getInt("id_aula")
        );
    }
}