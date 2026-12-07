package app.utl.sistemaUTL.Service;

import app.utl.sistemaUTL.DAO.AulaDAO;
import app.utl.sistemaUTL.Model.Aula;
import java.util.List;

/**
 * Reglas de la aplicación para `aula`.
 * Valida lo básico en Java antes de ir a MySQL (respuesta más rápida);
 * el procedimiento vuelve a validar y además revisa que el edificio exista
 * y que no haya duplicados.
 */
public class AulaService {
    private final AulaDAO dao = new AulaDAO();

    /** Da de alta un aula nueva. El tipo puede ser null. */
    public void guardar(String numero, String tipo, int idEdificio) throws Exception {
        validar(numero, tipo, idEdificio);
        dao.crear(new Aula(0, numero.trim(), limpiarTipo(tipo), idEdificio)); // id 0: lo genera MySQL
    }

    public List<Aula> listar() throws Exception { return dao.listar(); }

    /** Busca un aula por id; lanza error si no existe. */
    public Aula obtener(int id) throws Exception {
        validarId(id);
        Aula aula = dao.obtener(id);
        if (aula == null) throw new Exception("El aula no existe o está inactiva.");
        return aula;
    }

    public void actualizar(int id, String numero, String tipo, int idEdificio) throws Exception {
        validarId(id);
        validar(numero, tipo, idEdificio);
        dao.actualizar(new Aula(id, numero.trim(), limpiarTipo(tipo), idEdificio));
    }

    public void eliminar(int id) throws Exception {
        validarId(id);
        dao.eliminar(id);
    }

    private void validarId(int id) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID del aula debe ser mayor a 0.");
    }

    // Un tipo vacío se guarda como null (la columna acepta NULL)
    private String limpiarTipo(String tipo) {
        return (tipo == null || tipo.trim().isEmpty()) ? null : tipo.trim();
    }

    /**
     * Validaciones de número, tipo y edificio. El prefijo "[Java]" en los mensajes
     * indica que el error salió de aquí y no de MySQL.
     */
    private void validar(String numero, String tipo, int idEdificio) throws Exception {
        if (numero == null || numero.trim().isEmpty()) throw new Exception("[Java] El número del aula es obligatorio.");
        String limpio = numero.trim();
        if (limpio.length() > 20) throw new Exception("[Java] El número del aula no puede pasar de 20 caracteres.");
        // Aquí sí se permiten números solos (aula "101")
        if (!limpio.matches("^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ -]+$")) throw new Exception("[Java] El número del aula solo puede llevar letras, números, espacios y guiones.");

        String t = limpiarTipo(tipo);
        if (t != null && !t.equals("Salon") && !t.equals("Laboratorio de computo") && !t.equals("Auditorio")) {
            throw new Exception("[Java] El tipo de aula debe ser: Salon, Laboratorio de computo o Auditorio.");
        }

        if (idEdificio <= 0) throw new Exception("[Java] Debes seleccionar un edificio válido.");
    }
}