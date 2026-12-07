package app.utl.sistemaUTL.Service;

import app.utl.sistemaUTL.DAO.EdificioDAO;
import app.utl.sistemaUTL.Model.Edificio;
import java.util.List;

/**
 * Reglas de la aplicación para `edificio`.
 * Valida lo básico en Java antes de ir a MySQL (respuesta más rápida);
 * el procedimiento vuelve a validar y además revisa que el campus exista
 * y que no haya duplicados.
 */
public class EdificioService {
    private final EdificioDAO dao = new EdificioDAO();

    /** Da de alta un edificio nuevo. El tipo puede ser null. */
    public void guardar(String nombre, String tipo, int idCampus) throws Exception {
        validar(nombre, tipo, idCampus);
        dao.crear(new Edificio(0, nombre.trim(), limpiarTipo(tipo), idCampus)); // id 0: lo genera MySQL
    }

    public List<Edificio> listar() throws Exception { return dao.listar(); }

    /** Busca un edificio por id; lanza error si no existe. */
    public Edificio obtener(int id) throws Exception {
        validarId(id);
        Edificio edificio = dao.obtener(id);
        if (edificio == null) throw new Exception("El edificio no existe o está inactivo.");
        return edificio;
    }

    public void actualizar(int id, String nombre, String tipo, int idCampus) throws Exception {
        validarId(id);
        validar(nombre, tipo, idCampus);
        dao.actualizar(new Edificio(id, nombre.trim(), limpiarTipo(tipo), idCampus));
    }

    public void eliminar(int id) throws Exception {
        validarId(id);
        dao.eliminar(id);
    }

    private void validarId(int id) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID del edificio debe ser mayor a 0.");
    }

    // Un tipo vacío se guarda como null (la columna acepta NULL)
    private String limpiarTipo(String tipo) {
        return (tipo == null || tipo.trim().isEmpty()) ? null : tipo.trim();
    }

    /**
     * Validaciones de nombre, tipo y campus. El prefijo "[Java]" en los mensajes
     * indica que el error salió de aquí y no de MySQL.
     */
    private void validar(String nombre, String tipo, int idCampus) throws Exception {
        if (nombre == null || nombre.trim().isEmpty()) throw new Exception("[Java] El nombre del edificio es obligatorio.");
        String limpio = nombre.trim();
        if (limpio.length() > 60) throw new Exception("[Java] El nombre del edificio no puede pasar de 60 caracteres.");
        if (!limpio.matches("^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑüÜ .-]+$")) throw new Exception("[Java] El nombre del edificio contiene símbolos no permitidos.");
        if (!limpio.matches(".*[a-zA-ZáéíóúÁÉÍÓÚñÑ].*")) throw new Exception("[Java] El nombre del edificio debe contener letras, no solo números.");

        String t = limpiarTipo(tipo);
        if (t != null && !t.equals("Docencia") && !t.equals("Laboratorios") && !t.equals("Administrativo")) {
            throw new Exception("[Java] El tipo de edificio debe ser: Docencia, Laboratorios o Administrativo.");
        }

        if (idCampus <= 0) throw new Exception("[Java] Debes seleccionar un campus válido.");
    }
}