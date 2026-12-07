package app.utl.sistemaUTL.Service;

import app.utl.sistemaUTL.DOA.ClaseDAO;
import app.utl.sistemaUTL.DOA.IOperacionesCrud;
import app.utl.sistemaUTL.Model.Clase;

import java.util.List;

public class ClaseService {
    private final IOperacionesCrud<Clase> dao;

    public ClaseService() {
        this.dao = new ClaseDAO();
    }

    public ClaseService(IOperacionesCrud<Clase> dao) {
        this.dao = dao;
    }

    public int guardar(int idGrupo, int idMateria, int idProfesor) throws Exception {
        validar(idGrupo, idMateria, idProfesor);
        return dao.crear(new Clase(0, idGrupo, idMateria, idProfesor));
    }

    public List<Clase> listar() throws Exception {
        return dao.listar();
    }

    public Clase obtenerPorId(int id) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID de la clase debe ser mayor a 0.");
        return dao.obtenerPorId(id);
    }

    public void actualizar(int id, int idGrupo, int idMateria, int idProfesor) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID de la clase debe ser mayor a 0.");
        validar(idGrupo, idMateria, idProfesor);
        dao.actualizar(new Clase(id, idGrupo, idMateria, idProfesor));
    }

    public void eliminar(int id) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID de la clase debe ser mayor a 0.");
        dao.eliminar(id);
    }

    private void validar(int idGrupo, int idMateria, int idProfesor) throws Exception {
        if (idGrupo <= 0 || idMateria <= 0 || idProfesor <= 0) {
            throw new Exception("[Java] Debes seleccionar grupo, materia y profesor válidos.");
        }
    }
}