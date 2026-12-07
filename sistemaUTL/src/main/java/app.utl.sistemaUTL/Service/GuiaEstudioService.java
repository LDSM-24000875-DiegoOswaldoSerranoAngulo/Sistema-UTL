package app.utl.sistemaUTL.Service;

import app.utl.sistemaUTL.DOA.GuiaEstudioDAO;
import app.utl.sistemaUTL.Model.GuiaEstudio;
import java.util.List;

/**
 * Reglas de la aplicación para `guia_estudio`.
 * Valida lo básico en Java antes de ir a MySQL (respuesta más rápida);
 * el procedimiento vuelve a validar y además revisa duplicados.
 */
public class GuiaEstudioService {
    private final GuiaEstudioDAO dao = new GuiaEstudioDAO();

    /** Da de alta una guía nueva. */
    public void guardar(String area, String tema) throws Exception {
        validar(area, tema);
        dao.crear(new GuiaEstudio(0, area.trim(), tema.trim())); // id 0: lo genera MySQL
    }

    public List<GuiaEstudio> listar() throws Exception { return dao.listar(); }

    /** Busca una guía por id; lanza error si no existe. */
    public GuiaEstudio obtener(int id) throws Exception {
        validarId(id);
        GuiaEstudio guia = dao.obtener(id);
        if (guia == null) throw new Exception("La guía de estudio no existe o está inactiva.");
        return guia;
    }

    public void actualizar(int id, String area, String tema) throws Exception {
        validarId(id);
        validar(area, tema);
        dao.actualizar(new GuiaEstudio(id, area.trim(), tema.trim()));
    }

    public void eliminar(int id) throws Exception {
        validarId(id);
        dao.eliminar(id);
    }

    private void validarId(int id) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID de la guía de estudio debe ser mayor a 0.");
    }

    /**
     * Validaciones de área y tema. El prefijo "[Java]" en los mensajes indica
     * que el error salió de aquí y no de MySQL.
     */
    private void validar(String area, String tema) throws Exception {
        // Obligatorios
        if (area == null || area.trim().isEmpty()) throw new Exception("[Java] El área de la guía de estudio es obligatoria.");
        if (tema == null || tema.trim().isEmpty()) throw new Exception("[Java] El tema de la guía de estudio es obligatorio.");

        String areaLimpia = area.trim();
        String temaLimpio = tema.trim();

        // Longitud (area VARCHAR 50, tema VARCHAR 100)
        if (areaLimpia.length() > 50) throw new Exception("[Java] El área no puede pasar de 50 caracteres.");
        if (temaLimpio.length() > 100) throw new Exception("[Java] El tema no puede pasar de 100 caracteres.");

        // Formato
        if (!areaLimpia.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑüÜ ]+$")) throw new Exception("[Java] El área solo puede llevar letras y espacios.");
        if (!temaLimpio.matches("^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑüÜ .,()-]+$")) throw new Exception("[Java] El tema contiene símbolos no permitidos.");

        // El tema debe tener al menos una letra (no solo números o signos)
        if (!temaLimpio.matches(".*[a-zA-ZáéíóúÁÉÍÓÚñÑ].*")) throw new Exception("[Java] El tema debe contener letras, no solo números o signos.");
    }
}