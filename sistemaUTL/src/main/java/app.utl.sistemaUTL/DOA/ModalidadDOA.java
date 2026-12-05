package app.utl.sistemaUTL.DOA;

import app.utl.sistemaUTL.db.ConexionMySQL;
import app.utl.sistemaUTL.Model.Modalidad;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ModalidadDOA {
    public List<Modalidad> listar() throws SQLException {
        List<Modalidad> lista = new ArrayList<>();
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_modalidad_listar()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                lista.add(new Modalidad(rs.getInt("id_modalidad"), rs.getString("nombre_modalidad")));
            }
        }
        return lista;
    }
}