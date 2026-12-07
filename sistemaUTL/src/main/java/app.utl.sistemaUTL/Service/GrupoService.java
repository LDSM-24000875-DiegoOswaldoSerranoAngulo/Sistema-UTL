package app.utl.sistemaUTL.Service;

import app.utl.sistemaUTL.DOA.GrupoDAO;
import app.utl.sistemaUTL.DOA.IOperacionesCrud;
import app.utl.sistemaUTL.Model.Grupo;

import java.util.List;

public class GrupoService {
    private final IOperacionesCrud<Grupo> dao;

    public GrupoService() {
        this.dao = new GrupoDAO();
    }

    public GrupoService(IOperacionesCrud<Grupo> dao) {
        this.dao = dao;
    }

    public int guardar(String nombreGrupo, int cuatrimestre, int idCarrera, int idPeriodo) throws Exception {
        validar(nombreGrupo, cuatrimestre, idCarrera, idPeriodo);
        return dao.crear(new Grupo(0, nombreGrupo.trim(), cuatrimestre, idCarrera, idPeriodo));
    }

    public List<Grupo> listar() throws Exception {
        return dao.listar();
    }

    public Grupo obtenerPorId(int id) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID del grupo debe ser mayor a 0.");
        return dao.obtenerPorId(id);
    }

    public void actualizar(int id, String nombreGrupo, int cuatrimestre, int idCarrera, int idPeriodo) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID del grupo debe ser mayor a 0.");
        validar(nombreGrupo, cuatrimestre, idCarrera, idPeriodo);
        dao.actualizar(new Grupo(id, nombreGrupo.trim(), cuatrimestre, idCarrera, idPeriodo));
    }

    public void eliminar(int id) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID del grupo debe ser mayor a 0.");
        dao.eliminar(id);
    }

    private void validar(String nombreGrupo, int cuatrimestre, int idCarrera, int idPeriodo) throws Exception {
        if (nombreGrupo == null || nombreGrupo.trim().isEmpty()) {
            throw new Exception("[Java] El nombre del grupo es obligatorio.");
        }
        String limpio = nombreGrupo.trim();
        if (limpio.length() > 10) {
            throw new Exception("[Java] El nombre del grupo no puede superar los 10 caracteres.");
        }
        if (!limpio.matches("^[a-zA-Z0-9-]+$")) {
            throw new Exception("[Java] El nombre del grupo solo puede contener letras, números y guiones.");
        }
        if (cuatrimestre < 1 || cuatrimestre > 12) {
            throw new Exception("[Java] El cuatrimestre debe estar entre 1 y 12.");
        }
        if (idCarrera <= 0 || idPeriodo <= 0) {
            throw new Exception("[Java] Debes seleccionar una carrera y un periodo válidos.");
        }
    }
}