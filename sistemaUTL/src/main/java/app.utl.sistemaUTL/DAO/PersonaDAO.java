package app.utl.sistemaUTL.DAO;

import app.utl.sistemaUTL.db.ConexionMySQL;
import app.utl.sistemaUTL.Model.Persona;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos de la tabla `persona`.
 * Cada método llama a un procedimiento almacenado de MySQL (sp_persona_*),
 * que es donde viven las validaciones (rol, persona ligada, duplicados).
 *
 * La contraseña que llega aquí ya viene cifrada desde el Service; este DOA
 * nunca la lee de regreso (listar y obtener no la devuelven).
 *
 * Los errores de los procedimientos (SIGNAL) llegan como SQLException:
 *   getMessage()  -> texto para mostrar al usuario
 */
public class PersonaDAO {

    /** Devuelve los usuarios activos, ordenados por correo (sin contraseña). */
    public List<Persona> listar() throws SQLException {
        List<Persona> lista = new ArrayList<>();
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_persona_listar()}");
             ResultSet rs = cs.executeQuery()) {
            while (rs.next()) {
                lista.add(armar(rs));
            }
        }
        return lista;
    }

    /** Busca un usuario por id. Devuelve null si no existe o está inactivo. */
    public Persona obtener(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_persona_obtener(?)}")) {
            cs.setInt(1, id);
            try (ResultSet rs = cs.executeQuery()) {
                // Si el procedimiento no regresa filas, el usuario no existe
                if (rs.next()) {
                    return armar(rs);
                }
            }
        }
        return null;
    }

    /** Inserta un usuario nuevo (con la contraseña ya cifrada) y devuelve su id. */
    public int crear(Persona p) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_persona_crear(?, ?, ?, ?, ?, ?, ?)}")) {
            cs.setString(1, p.getCorreo());
            cs.setString(2, p.getContrasenia());
            cs.setInt(3, p.getIdRol());
            asignarIdONulo(cs, 4, p.getIdAspirante());
            asignarIdONulo(cs, 5, p.getIdAlumno());
            asignarIdONulo(cs, 6, p.getIdProfesor());
            asignarIdONulo(cs, 7, p.getIdAdministrativo());
            // El procedimiento termina con un SELECT del id, por eso se usa
            // executeQuery y no execute
            try (ResultSet rs = cs.executeQuery()) {
                rs.next();
                return rs.getInt("id_persona");
            }
        }
    }

    /** Cambia correo, rol y a quién está ligado el usuario (no toca la contraseña). */
    public void actualizar(Persona p) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_persona_actualizar(?, ?, ?, ?, ?, ?, ?)}")) {
            cs.setInt(1, p.getIdPersona());
            cs.setString(2, p.getCorreo());
            cs.setInt(3, p.getIdRol());
            asignarIdONulo(cs, 4, p.getIdAspirante());
            asignarIdONulo(cs, 5, p.getIdAlumno());
            asignarIdONulo(cs, 6, p.getIdProfesor());
            asignarIdONulo(cs, 7, p.getIdAdministrativo());
            cs.execute();
        }
    }

    /** Guarda una contraseña nueva (ya cifrada) para el usuario. */
    public void cambiarContrasenia(int id, String hash) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_persona_cambiar_contrasenia(?, ?)}")) {
            cs.setInt(1, id);
            cs.setString(2, hash);
            cs.execute();
        }
    }

    /** Borrado lógico: el procedimiento pone activo = 0, no elimina la fila. */
    public void eliminar(int id) throws SQLException {
        try (Connection conn = ConexionMySQL.getConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_persona_eliminar(?)}")) {
            cs.setInt(1, id);
            cs.execute();
        }
    }

    // Los 4 ids de "a quién está ligado" pueden ser null: en ese caso se manda NULL a MySQL
    private void asignarIdONulo(CallableStatement cs, int posicion, Integer id) throws SQLException {
        if (id == null) {
            cs.setNull(posicion, Types.INTEGER);
        } else {
            cs.setInt(posicion, id);
        }
    }

    // getInt devuelve 0 si la columna era NULL, por eso se revisa wasNull
    private Integer leerIdONulo(ResultSet rs, String columna) throws SQLException {
        int valor = rs.getInt(columna);
        return rs.wasNull() ? null : valor;
    }

    // Convierte una fila del ResultSet en un objeto Persona (sin contraseña)
    private Persona armar(ResultSet rs) throws SQLException {
        Persona p = new Persona(
                rs.getInt("id_persona"),
                rs.getString("correo"),
                null,
                rs.getInt("id_rol"),
                leerIdONulo(rs, "id_aspirante"),
                leerIdONulo(rs, "id_alumno"),
                leerIdONulo(rs, "id_profesor"),
                leerIdONulo(rs, "id_administrativo"));
        p.setUltimoAcceso(rs.getTimestamp("ultimo_acceso"));
        return p;
    }
}