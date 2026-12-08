package app.utl.sistemaUTL.Service;

import app.utl.sistemaUTL.DAO.MateriaDAO;
import app.utl.sistemaUTL.Model.Materia;

import java.util.List;

public class MateriaService {
    private final MateriaDAO dao = new MateriaDAO();

    public void guardar(String nombre, String tipo) throws Exception {
        validar(nombre, tipo);
        dao.crear(new Materia(0, nombre.trim(), tipo));
    }

    public List<Materia> listar() throws Exception {
        return dao.listar();
    }

    public Materia obtener(int id) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID de la materia debe ser mayor a 0.");
        Materia m = dao.obtenerPorId(id);
        if (m == null) throw new Exception("La materia no existe o está inactiva.");
        return m;
    }

    public void actualizar(int id, String nombre, String tipo) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID de la materia debe ser mayor a 0.");
        validar(nombre, tipo);
        dao.actualizar(new Materia(id, nombre.trim(), tipo));
    }

    public void eliminar(int id) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID de la materia debe ser mayor a 0.");
        dao.eliminar(id);
    }

    private void validar(String nombre, String tipo) throws Exception {
        if (nombre == null || nombre.trim().isEmpty()) throw new Exception("[Java] El nombre de la materia es obligatorio.");
        String limpio = nombre.trim();
        if (limpio.length() > 80) throw new Exception("[Java] El nombre de la materia no puede pasar de 80 caracteres.");
        if (!limpio.matches("^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ ]+$")) throw new Exception("[Java] No se permiten símbolos especiales en la materia.");
        if (limpio.matches("^[0-9 ]+$")) throw new Exception("[Java] El nombre de la materia debe incluir letras, no solo números.");
        if (tipo != null && !tipo.equals("Tronco comun") && !tipo.equals("Especialidad") && !tipo.equals("Nivelacion")) {
            throw new Exception("[Java] Tipo inválido. Elige: Tronco comun, Especialidad o Nivelacion.");
        }
    }
}
