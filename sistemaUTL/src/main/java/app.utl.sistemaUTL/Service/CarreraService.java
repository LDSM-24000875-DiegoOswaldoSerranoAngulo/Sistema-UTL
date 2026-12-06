package app.utl.sistemaUTL.Service;

import app.utl.sistemaUTL.DOA.CarreraDOA;
import app.utl.sistemaUTL.Model.Carrera;
import java.math.BigDecimal;
import java.util.List;

/**
 * Reglas de la aplicación para `carrera`.
 * Valida lo básico en Java antes de ir a MySQL (respuesta más rápida);
 * el procedimiento vuelve a validar y además revisa que campus, modalidad y
 * plan existan, y que no haya duplicados.
 */
public class CarreraService {
    private final CarreraDOA dao = new CarreraDOA();

    /** Da de alta una carrera nueva. idPlanEstudio puede ser null (sin plan). */
    public void guardar(String nombre, double duracionAnios, int idCampus, int idModalidad, Integer idPlanEstudio) throws Exception {
        validar(nombre, duracionAnios, idCampus, idModalidad, idPlanEstudio);
        // BigDecimal.valueOf evita errores de redondeo de double (3.8 queda como 3.8)
        dao.crear(new Carrera(0, nombre.trim(), BigDecimal.valueOf(duracionAnios), idCampus, idModalidad, idPlanEstudio)); // id 0: lo genera MySQL
    }

    public List<Carrera> listar() throws Exception { return dao.listar(); }

    /** Busca una carrera por id; lanza error si no existe. */
    public Carrera obtener(int id) throws Exception {
        validarId(id);
        Carrera carrera = dao.obtener(id);
        if (carrera == null) throw new Exception("La carrera no existe o está inactiva.");
        return carrera;
    }

    public void actualizar(int id, String nombre, double duracionAnios, int idCampus, int idModalidad, Integer idPlanEstudio) throws Exception {
        validarId(id);
        validar(nombre, duracionAnios, idCampus, idModalidad, idPlanEstudio);
        dao.actualizar(new Carrera(id, nombre.trim(), BigDecimal.valueOf(duracionAnios), idCampus, idModalidad, idPlanEstudio));
    }

    public void eliminar(int id) throws Exception {
        validarId(id);
        dao.eliminar(id);
    }

    private void validarId(int id) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID de la carrera debe ser mayor a 0.");
    }

    /**
     * Validaciones de nombre, duración y llaves foráneas. El prefijo "[Java]" en
     * los mensajes indica que el error salió de aquí y no de MySQL.
     */
    private void validar(String nombre, double duracionAnios, int idCampus, int idModalidad, Integer idPlanEstudio) throws Exception {
        if (nombre == null || nombre.trim().isEmpty()) throw new Exception("[Java] El nombre de la carrera es obligatorio.");
        String limpio = nombre.trim();
        if (limpio.length() > 80) throw new Exception("[Java] El nombre de la carrera no puede pasar de 80 caracteres.");
        if (!limpio.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑüÜ .,()-]+$")) throw new Exception("[Java] El nombre de la carrera solo puede llevar letras, espacios y los signos . , ( ) -");
        if (!limpio.matches(".*[a-zA-ZáéíóúÁÉÍÓÚñÑ].*")) throw new Exception("[Java] El nombre de la carrera debe contener letras.");

        // Duración: mayor a 0, máximo 10 años y un solo decimal (Ej. 2.0 o 3.8)
        if (duracionAnios <= 0 || duracionAnios > 10) throw new Exception("[Java] La duración debe ser mayor a 0 y no más de 10 años.");
        if (BigDecimal.valueOf(duracionAnios).stripTrailingZeros().scale() > 1) throw new Exception("[Java] La duración solo puede tener un decimal (Ej. 2.0 o 3.8).");

        if (idCampus <= 0) throw new Exception("[Java] Debes seleccionar un campus válido.");
        if (idModalidad <= 0) throw new Exception("[Java] Debes seleccionar una modalidad válida.");
        if (idPlanEstudio != null && idPlanEstudio <= 0) throw new Exception("[Java] El plan de estudio seleccionado no es válido.");
    }
}