package app.utl.sistemaUTL.DOA;

import app.utl.sistemaUTL.Model.HorarioClase;
import app.utl.sistemaUTL.db.ConexionMySQL;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HorarioClaseDAO implements IOperacionesCrud<HorarioClase> {

    @Override
    public int crear(HorarioClase h) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_horario_clase_crear(?, ?, ?, ?, ?)}")) {
            cs.setInt(1, h.getIdClase());
            cs.setInt(2, h.getIdAula());
            cs.setString(3, h.getDiaSemana());
            cs.setTime(4, h.getHoraInicio());
            cs.setTime(5, h.getHoraFin());

            try (ResultSet rs = cs.executeQuery()) {
                return rs.next() ? rs.getInt("id_horario") : 0;
            }
        }
    }

    @Override
    public List<HorarioClase> listar() throws SQLException {
        List<HorarioClase> lista = new ArrayList<>();
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_horario_clase_listar()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }
        return lista;
    }

    @Override
    public HorarioClase obtenerPorId(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_horario_clase_obtener(?)}")) {
            cs.setInt(1, id);
            try (ResultSet rs = cs.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    @Override
    public void actualizar(HorarioClase h) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_horario_clase_actualizar(?, ?, ?, ?, ?, ?)}")) {
            cs.setInt(1, h.getIdHorario());
            cs.setInt(2, h.getIdClase());
            cs.setInt(3, h.getIdAula());
            cs.setString(4, h.getDiaSemana());
            cs.setTime(5, h.getHoraInicio());
            cs.setTime(6, h.getHoraFin());
            cs.execute();
        }
    }

    @Override
    public void eliminar(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_horario_clase_eliminar(?)}")) {
            cs.setInt(1, id);
            cs.execute();
        }
    }

    private HorarioClase mapear(ResultSet rs) throws SQLException {
        return new HorarioClase(
                rs.getInt("id_horario"),
                rs.getInt("id_clase"),
                rs.getInt("id_aula"),
                rs.getString("dia_semana"),
                rs.getTime("hora_inicio"),
                rs.getTime("hora_fin")
        );
    }
}