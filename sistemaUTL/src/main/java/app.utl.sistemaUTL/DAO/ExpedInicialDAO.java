package app.utl.sistemaUTL.DAO;

import app.utl.sistemaUTL.Model.ExpedInicial;
import app.utl.sistemaUTL.db.ConexionMySQL;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ExpedInicialDAO implements IOperacionesCrud<ExpedInicial> {

    @Override
    public int crear(ExpedInicial exp) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_exped_inicial_crear(?, ?, ?, ?, ?, ?)}")) {
            cs.setBoolean(1, exp.isActaNacimiento());
            cs.setBoolean(2, exp.isCurp());
            cs.setBoolean(3, exp.isCertificadoBachillerato());
            cs.setDate(4, exp.getFechaRevision());
            cs.setInt(5, exp.getIdAspirante());
            cs.setObject(6, exp.getIdAdministrativo(), Types.INTEGER);

            try (ResultSet rs = cs.executeQuery()) {
                return rs.next() ? rs.getInt("id_exped_inicial") : 0;
            }
        }
    }

    @Override
    public List<ExpedInicial> listar() throws SQLException {
        List<ExpedInicial> lista = new ArrayList<>();
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_exped_inicial_listar()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }
        return lista;
    }

    @Override
    public ExpedInicial obtenerPorId(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_exped_inicial_obtener(?)}")) {
            cs.setInt(1, id);
            try (ResultSet rs = cs.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    @Override
    public void actualizar(ExpedInicial exp) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_exped_inicial_actualizar(?, ?, ?, ?, ?, ?)}")) {
            cs.setInt(1, exp.getIdExpedInicial());
            cs.setBoolean(2, exp.isActaNacimiento());
            cs.setBoolean(3, exp.isCurp());
            cs.setBoolean(4, exp.isCertificadoBachillerato());
            cs.setDate(5, exp.getFechaRevision());
            cs.setObject(6, exp.getIdAdministrativo(), Types.INTEGER);
            cs.execute();
        }
    }

    @Override
    public void eliminar(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_exped_inicial_eliminar(?)}")) {
            cs.setInt(1, id);
            cs.execute();
        }
    }

    private ExpedInicial mapear(ResultSet rs) throws SQLException {
        return new ExpedInicial(
                rs.getInt("id_exped_inicial"),
                rs.getBoolean("acta_nacimiento"),
                rs.getBoolean("curp"),
                rs.getBoolean("certificado_bachillerato"),
                rs.getString("estatus"),
                rs.getDate("fecha_revision"),
                rs.getInt("id_aspirante"),
                rs.getObject("id_administrativo", Integer.class)
        );
    }
}