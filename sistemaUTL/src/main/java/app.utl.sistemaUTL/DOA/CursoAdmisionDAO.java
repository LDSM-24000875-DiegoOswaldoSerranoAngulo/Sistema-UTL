package app.utl.sistemaUTL.DOA;

import app.utl.sistemaUTL.Model.CursoAdmision;
import app.utl.sistemaUTL.db.ConexionMySQL;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CursoAdmisionDAO implements IOperacionesCrud<CursoAdmision> {

    @Override
    public int crear(CursoAdmision c) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_curso_admision_crear(?, ?, ?, ?, ?, ?, ?)}")) {
            cs.setString(1, c.getTipoCurso());
            cs.setDate(2, c.getFechaInicio());
            cs.setDate(3, c.getFechaFin());
            cs.setInt(4, c.getIdMateria());
            cs.setInt(5, c.getIdProfesor());
            cs.setInt(6, c.getIdAula());
            cs.setInt(7, c.getIdPeriodo());

            try (ResultSet rs = cs.executeQuery()) {
                return rs.next() ? rs.getInt("id_curso_admision") : 0;
            }
        }
    }

    @Override
    public List<CursoAdmision> listar() throws SQLException {
        List<CursoAdmision> lista = new ArrayList<>();
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_curso_admision_listar()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }
        return lista;
    }

    @Override
    public CursoAdmision obtenerPorId(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_curso_admision_obtener(?)}")) {
            cs.setInt(1, id);
            try (ResultSet rs = cs.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    @Override
    public void actualizar(CursoAdmision c) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_curso_admision_actualizar(?, ?, ?, ?, ?, ?, ?, ?)}")) {
            cs.setInt(1, c.getIdCursoAdmision());
            cs.setString(2, c.getTipoCurso());
            cs.setDate(3, c.getFechaInicio());
            cs.setDate(4, c.getFechaFin());
            cs.setInt(5, c.getIdMateria());
            cs.setInt(6, c.getIdProfesor());
            cs.setInt(7, c.getIdAula());
            cs.setInt(8, c.getIdPeriodo());
            cs.execute();
        }
    }

    @Override
    public void eliminar(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_curso_admision_eliminar(?)}")) {
            cs.setInt(1, id);
            cs.execute();
        }
    }

    private CursoAdmision mapear(ResultSet rs) throws SQLException {
        return new CursoAdmision(
                rs.getInt("id_curso_admision"),
                rs.getString("tipo_curso"),
                rs.getDate("fecha_inicio"),
                rs.getDate("fecha_fin"),
                rs.getInt("id_materia"),
                rs.getInt("id_profesor"),
                rs.getInt("id_aula"),
                rs.getInt("id_periodo")
        );
    }
}