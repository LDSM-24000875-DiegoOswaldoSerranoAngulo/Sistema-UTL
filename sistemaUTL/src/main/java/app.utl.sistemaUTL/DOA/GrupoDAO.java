package app.utl.sistemaUTL.DOA;

import app.utl.sistemaUTL.Model.Grupo;
import app.utl.sistemaUTL.db.ConexionMySQL;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GrupoDAO implements IOperacionesCrud<Grupo> {

    @Override
    public int crear(Grupo g) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_grupo_crear(?, ?, ?, ?)}")) {
            cs.setString(1, g.getNombreGrupo());
            cs.setInt(2, g.getCuatrimestre());
            cs.setInt(3, g.getIdCarrera());
            cs.setInt(4, g.getIdPeriodo());

            try (ResultSet rs = cs.executeQuery()) {
                return rs.next() ? rs.getInt("id_grupo") : 0;
            }
        }
    }

    @Override
    public List<Grupo> listar() throws SQLException {
        List<Grupo> lista = new ArrayList<>();
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_grupo_listar()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }
        return lista;
    }

    @Override
    public Grupo obtenerPorId(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_grupo_obtener(?)}")) {
            cs.setInt(1, id);
            try (ResultSet rs = cs.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    @Override
    public void actualizar(Grupo g) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_grupo_actualizar(?, ?, ?, ?, ?)}")) {
            cs.setInt(1, g.getIdGrupo());
            cs.setString(2, g.getNombreGrupo());
            cs.setInt(3, g.getCuatrimestre());
            cs.setInt(4, g.getIdCarrera());
            cs.setInt(5, g.getIdPeriodo());
            cs.execute();
        }
    }

    @Override
    public void eliminar(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_grupo_eliminar(?)}")) {
            cs.setInt(1, id);
            cs.execute();
        }
    }

    private Grupo mapear(ResultSet rs) throws SQLException {
        return new Grupo(
                rs.getInt("id_grupo"),
                rs.getString("nombre_grupo"),
                rs.getInt("cuatrimestre"),
                rs.getInt("id_carrera"),
                rs.getInt("id_periodo")
        );
    }
}