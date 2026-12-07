package app.utl.sistemaUTL.Service;

import app.utl.sistemaUTL.DOA.ExpedInicialDOA;
import app.utl.sistemaUTL.DOA.IOperacionesCrud;
import app.utl.sistemaUTL.Model.ExpedInicial;

import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class ExpedInicialService {
    private final IOperacionesCrud<ExpedInicial> dao;

    public ExpedInicialService() {
        this.dao = new ExpedInicialDOA();
    }

    public ExpedInicialService(IOperacionesCrud<ExpedInicial> dao) {
        this.dao = dao;
    }

    public int guardar(boolean actaNacimiento, boolean curp, boolean certificadoBachillerato,
                       String fechaRevisionStr, int idAspirante, Integer idAdministrativo) throws Exception {
        if (idAspirante <= 0) throw new Exception("[Java] Debes seleccionar un aspirante válido.");
        if (idAdministrativo != null && idAdministrativo <= 0) {
            throw new Exception("[Java] El administrativo seleccionado no es válido.");
        }
        Date fechaRevision = parsearFechaOpcional(fechaRevisionStr);

        ExpedInicial exp = new ExpedInicial(
                0, actaNacimiento, curp, certificadoBachillerato, null,
                fechaRevision, idAspirante, idAdministrativo
        );
        return dao.crear(exp);
    }

    public List<ExpedInicial> listar() throws Exception {
        return dao.listar();
    }

    public ExpedInicial obtenerPorId(int id) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID del expediente debe ser mayor a 0.");
        return dao.obtenerPorId(id);
    }

    public void actualizar(int id, boolean actaNacimiento, boolean curp, boolean certificadoBachillerato,
                           String fechaRevisionStr, Integer idAdministrativo) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID del expediente debe ser mayor a 0.");
        if (idAdministrativo != null && idAdministrativo <= 0) {
            throw new Exception("[Java] El administrativo seleccionado no es válido.");
        }
        Date fechaRevision = parsearFechaOpcional(fechaRevisionStr);

        ExpedInicial exp = new ExpedInicial(
                id, actaNacimiento, curp, certificadoBachillerato, null,
                fechaRevision, 0, idAdministrativo
        );
        dao.actualizar(exp);
    }

    public void eliminar(int id) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID del expediente debe ser mayor a 0.");
        dao.eliminar(id);
    }

    private Date parsearFechaOpcional(String fechaStr) throws Exception {
        if (fechaStr == null || fechaStr.trim().isEmpty()) return null;
        try {
            return Date.valueOf(LocalDate.parse(fechaStr.trim()));
        } catch (DateTimeParseException e) {
            throw new Exception("[Java] Formato de fecha inválido. Usa YYYY-MM-DD.");
        }
    }
}