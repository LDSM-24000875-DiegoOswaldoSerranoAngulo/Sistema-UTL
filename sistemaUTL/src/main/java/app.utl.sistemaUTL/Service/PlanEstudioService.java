package app.utl.sistemaUTL.Service;

import app.utl.sistemaUTL.DAO.PlanEstudioDAO;
import app.utl.sistemaUTL.Model.PlanEstudio;

import java.util.List;

public class PlanEstudioService {
    private final PlanEstudioDAO dao = new PlanEstudioDAO();

    public void guardar(String nombre, String anioStr) throws Exception {
        int anio = validar(nombre, anioStr);
        dao.crear(new PlanEstudio(0, nombre.trim(), anio));
    }

    public List<PlanEstudio> listar() throws Exception {
        return dao.listar();
    }

    public PlanEstudio obtener(int id) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID del plan debe ser mayor a 0.");
        PlanEstudio pe = dao.obtenerPorId(id);
        if (pe == null) throw new Exception("El plan de estudio no existe o está inactivo.");
        return pe;
    }

    public void actualizar(int id, String nombre, String anioStr) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID del plan debe ser mayor a 0.");
        int anio = validar(nombre, anioStr);
        dao.actualizar(new PlanEstudio(id, nombre.trim(), anio));
    }

    public void eliminar(int id) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID del plan debe ser mayor a 0.");
        dao.eliminar(id);
    }

    private int validar(String nombre, String anioStr) throws Exception {
        if (nombre == null || nombre.trim().isEmpty()) throw new Exception("[Java] El nombre del plan de estudio es obligatorio.");
        String limpio = nombre.trim();
        if (limpio.length() > 60) throw new Exception("[Java] El nombre del plan no puede pasar de 60 caracteres.");
        if (!limpio.matches("^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ .-]+$")) throw new Exception("[Java] El plan contiene símbolos no permitidos.");
        if (limpio.matches("^[0-9 .-]+$")) throw new Exception("[Java] El plan debe llevar texto (Ej. TSU en TI 2024), no solo números.");

        int anio;
        try {
            anio = Integer.parseInt(anioStr.trim());
        } catch (NumberFormatException | NullPointerException e) {
            throw new Exception("[Java] El año debe ser un número válido (Ej. 2024).");
        }
        if (anio < 1995 || anio > 2100) throw new Exception("[Java] El año del plan debe estar entre 1995 y 2100.");
        return anio;
    }
}
