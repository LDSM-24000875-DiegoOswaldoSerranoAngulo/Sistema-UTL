package app.utl.sistemaUTL.DOA;

import app.utl.sistemaUTL.Model.Clase;
import app.utl.sistemaUTL.db.ConexionMySQL;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClaseDOA implements IOperacionesCrud<Clase> {

    @Override
    public int crear(Clase c) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_clase_crear(?, ?, ?)}")) {
            cs.setInt(1, c.getIdGrupo());
            cs.setInt(2, c.getIdMateria());
            cs.setInt(3, c.getIdProfesor());

            try (ResultSet rs = cs.executeQuery()) {
                return rs.next() ? rs.getInt("id_clase") : 0;
            }
        }
    }

    @Override
    public List<Clase> listar() throws SQLException {
        List<Clase> lista = new ArrayList<>();
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_clase_listar()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }
        return lista;
    }

    @Override
    public Clase obtenerPorId(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_clase_obtener(?)}")) {
            cs.setInt(1, id);
            try (ResultSet rs = cs.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    @Override
    public void actualizar(Clase c) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_clase_actualizar(?, ?, ?, ?)}")) {
            cs.setInt(1, c.getIdClase());
            cs.setInt(2, c.getIdGrupo());
            cs.setInt(3, c.getIdMateria());
            cs.setInt(4, c.getIdProfesor());
            cs.execute();
        }
    }

    @Override
    public void eliminar(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_clase_eliminar(?)}")) {
            cs.setInt(1, id);
            cs.execute();
        }
    }

    private Clase mapear(ResultSet rs) throws SQLException {
        return new Clase(
                rs.getInt("id_clase"),
                rs.getInt("id_grupo"),
                rs.getInt("id_materia"),
                rs.getInt("id_profesor")
        );
    }
}