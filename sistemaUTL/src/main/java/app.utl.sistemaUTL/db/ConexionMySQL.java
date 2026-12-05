package app.utl.sistemaUTL.db;


import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConexionMySQL {
    private static final Properties props = new Properties();

    static {
        try (InputStream input = ConexionMySQL.class.getClassLoader().getResourceAsStream("application.properties")) {
            if (input == null) {
                throw new RuntimeException("No se encontró el archivo application.properties en resources/src.");
            }
            props.load(input);
        } catch (Exception e) {
            throw new RuntimeException("Error al leer application.properties: " + e.getMessage(), e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                props.getProperty("db.url"),
                props.getProperty("db.user"),
                props.getProperty("db.password")
        );
    }
}
