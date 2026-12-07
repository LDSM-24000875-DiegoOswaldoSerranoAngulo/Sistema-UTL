package app.utl.sistemaUTL.Service;

import app.utl.sistemaUTL.DOA.RolDAO;
import app.utl.sistemaUTL.Model.Rol;
import java.util.List;

/**
 * Reglas de la aplicación para `rol`.
 * Valida lo básico en Java antes de ir a MySQL (respuesta más rápida);
 * el procedimiento vuelve a validar y además revisa duplicados.
 */
public class RolService {
    private final RolDAO dao = new RolDAO();

    /** Da de alta un rol nuevo. */
    public void guardar(String nombre) throws Exception {
        validar(nombre);
        dao.crear(new Rol(0, nombre.trim())); // id 0: lo genera MySQL
    }

    public List<Rol> listar() throws Exception { return dao.listar(); }

    /** Busca un rol por id; lanza error si no existe. */
    public Rol obtener(int id) throws Exception {
        if (id <= 0) throw new Exception("El ID del rol debe ser mayor a 0.");
        Rol rol = dao.obtener(id);
        if (rol == null) throw new Exception("El rol no existe o está inactivo.");
        return rol;
    }

    public void actualizar(int id, String nombre) throws Exception {
        if (id <= 0) throw new Exception("El ID del rol debe ser mayor a 0.");
        validar(nombre);
        dao.actualizar(new Rol(id, nombre.trim()));
    }

    public void eliminar(int id) throws Exception {
        if (id <= 0) throw new Exception("El ID del rol debe ser mayor a 0.");
        dao.eliminar(id);
    }

    /**
     * Validaciones del nombre. El prefijo "[Java]" en los mensajes indica
     * que el error salió de aquí y no de MySQL.
     */
    private void validar(String nombre) throws Exception {
        if (nombre == null || nombre.trim().isEmpty()) throw new Exception("[Java] El nombre del rol es obligatorio.");
        String limpio = nombre.trim();
        if (limpio.length() > 30) throw new Exception("[Java] El nombre del rol no puede pasar de 30 caracteres.");
        if (!limpio.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$")) throw new Exception("[Java] El nombre del rol solo puede llevar letras y espacios.");
    }
}