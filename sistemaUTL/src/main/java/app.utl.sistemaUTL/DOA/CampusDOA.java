package app.utl.sistemaUTL.DOA;

import app.utl.sistemaUTL.db.ConexionMySQL;
import app.utl.sistemaUTL.Model.Campus;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CampusDOA {
    public List<Campus> listar() throws SQLException {
        List<Campus> lista = new ArrayList<>();
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_campus_listar()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                lista.add(new Campus(rs.getInt("id_campus"), rs.getString("nombre_campus")));
            }
        }
        return lista;
    }
}
