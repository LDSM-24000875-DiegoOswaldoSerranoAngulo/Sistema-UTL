package app.utl.sistemaUTL.Service;

import app.utl.sistemaUTL.DAO.PlanMateriaDAO;
import app.utl.sistemaUTL.Model.PlanMateria;
import java.util.List;

/**
 * Reglas de la aplicación para `plan_materia`.
 * Valida lo básico en Java antes de ir a MySQL (respuesta más rápida);
 * el procedimiento vuelve a validar y además revisa que el plan y la materia
 * existan y que la materia no esté repetida en el mismo plan.
 */
public class PlanMateriaService {
    private final PlanMateriaDAO dao = new PlanMateriaDAO();

    /** Asigna una materia a un plan de estudio en un cuatrimestre. */
    public void guardar(int idPlan, int idMateria, int cuatrimestre) throws Exception {
        validarIds(idPlan, idMateria);
        validarCuatrimestre(cuatrimestre);
        dao.crear(new PlanMateria(idPlan, idMateria, cuatrimestre));
    }

    public List<PlanMateria> listar() throws Exception { return dao.listar(); }

    /** Busca una asignación por plan y materia; lanza error si no existe. */
    public PlanMateria obtener(int idPlan, int idMateria) throws Exception {
        validarIds(idPlan, idMateria);
        PlanMateria pm = dao.obtener(idPlan, idMateria);
        if (pm == null) throw new Exception("Esa materia no está asignada a ese plan de estudio.");
        return pm;
    }

    /** Cambia el cuatrimestre en el que se lleva la materia dentro del plan. */
    public void actualizar(int idPlan, int idMateria, int cuatrimestre) throws Exception {
        validarIds(idPlan, idMateria);
        validarCuatrimestre(cuatrimestre);
        dao.actualizar(new PlanMateria(idPlan, idMateria, cuatrimestre));
    }

    /** Quita la materia del plan (borrado físico). */
    public void eliminar(int idPlan, int idMateria) throws Exception {
        validarIds(idPlan, idMateria);
        dao.eliminar(idPlan, idMateria);
    }

    /**
     * Validaciones en Java. El prefijo "[Java]" en los mensajes indica
     * que el error salió de aquí y no de MySQL.
     */
    private void validarIds(int idPlan, int idMateria) throws Exception {
        if (idPlan <= 0) throw new Exception("[Java] Debes seleccionar un plan de estudio válido.");
        if (idMateria <= 0) throw new Exception("[Java] Debes seleccionar una materia válida.");
    }

    private void validarCuatrimestre(int cuatrimestre) throws Exception {
        if (cuatrimestre < 1 || cuatrimestre > 12) throw new Exception("[Java] El cuatrimestre debe estar entre 1 y 12.");
    }
}