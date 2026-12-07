package app.utl.sistemaUTL.DOA;

import app.utl.sistemaUTL.Model.Pago;
import app.utl.sistemaUTL.db.ConexionMySQL;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PagoDOA implements IOperacionesLectura<Pago> {

    @Override
    public int crear(Pago p) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_pago_crear(?, ?, ?, ?, ?, ?, ?, ?)}")) {
            cs.setString(1, p.getTipoPago());
            cs.setBigDecimal(2, p.getMonto());
            cs.setString(3, p.getReferenciaBancaria());
            cs.setString(4, p.getEstatus());
            cs.setDate(5, p.getFechaPago());
            cs.setInt(6, p.getIdAspirante());
            cs.setObject(7, p.getIdGuiaEstudio(), Types.INTEGER);
            cs.setObject(8, p.getIdCursoAdmision(), Types.INTEGER);

            try (ResultSet rs = cs.executeQuery()) {
                return rs.next() ? rs.getInt("id_pago") : 0;
            }
        }
    }

    @Override
    public List<Pago> listar() throws SQLException {
        List<Pago> lista = new ArrayList<>();
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_pago_listar()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }
        return lista;
    }

    @Override
    public Pago obtenerPorId(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_pago_obtener(?)}")) {
            cs.setInt(1, id);
            try (ResultSet rs = cs.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    public void actualizarEstatus(int idPago, String estatus, Date fechaPago) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_pago_actualizar(?, ?, ?)}")) {
            cs.setInt(1, idPago);
            cs.setString(2, estatus);
            cs.setDate(3, fechaPago);
            cs.execute();
        }
    }

    private Pago mapear(ResultSet rs) throws SQLException {
        return new Pago(
                rs.getInt("id_pago"),
                rs.getString("tipo_pago"),
                rs.getBigDecimal("monto"),
                rs.getString("referencia_bancaria"),
                rs.getString("estatus"),
                rs.getDate("fecha_pago"),
                rs.getInt("id_aspirante"),
                rs.getObject("id_guia_estudio", Integer.class),
                rs.getObject("id_curso_admision", Integer.class),
                rs.getTimestamp("created_at")
        );
    }
}