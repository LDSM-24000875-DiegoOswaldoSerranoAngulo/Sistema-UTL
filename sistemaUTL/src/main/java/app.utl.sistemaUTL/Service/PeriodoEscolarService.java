package app.utl.sistemaUTL.Service;

import app.utl.sistemaUTL.DAO.PeriodoEscolarDAO;
import app.utl.sistemaUTL.Model.PeriodoEscolar;

import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class PeriodoEscolarService {
    private final PeriodoEscolarDAO dao = new PeriodoEscolarDAO();

    public void guardar(String nombre, String fechaInicioStr, String fechaFinStr) throws Exception {
        validar(nombre, fechaInicioStr, fechaFinStr);
        dao.crear(new PeriodoEscolar(0, nombre.trim(), Date.valueOf(fechaInicioStr.trim()), Date.valueOf(fechaFinStr.trim())));
    }

    public List<PeriodoEscolar> listar() throws Exception {
        return dao.listar();
    }

    public PeriodoEscolar obtener(int id) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID del periodo debe ser mayor a 0.");
        PeriodoEscolar p = dao.obtenerPorId(id);
        if (p == null) throw new Exception("El periodo escolar no existe o está inactivo.");
        return p;
    }

    public void actualizar(int id, String nombre, String fechaInicioStr, String fechaFinStr) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID del periodo debe ser mayor a 0.");
        validar(nombre, fechaInicioStr, fechaFinStr);
        dao.actualizar(new PeriodoEscolar(id, nombre.trim(), Date.valueOf(fechaInicioStr.trim()), Date.valueOf(fechaFinStr.trim())));
    }

    public void eliminar(int id) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID del periodo debe ser mayor a 0.");
        dao.eliminar(id);
    }

    private void validar(String nombre, String fechaInicioStr, String fechaFinStr) throws Exception {
        if (nombre == null || nombre.trim().isEmpty()) throw new Exception("[Java] El nombre del periodo es obligatorio.");
        String limpio = nombre.trim();
        if (limpio.length() > 30) throw new Exception("[Java] El nombre del periodo no puede pasar de 30 caracteres.");
        if (!limpio.matches("^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ -]+$")) throw new Exception("[Java] Solo se permiten letras, números, espacios y guiones.");
        if (limpio.matches("^[0-9 -]+$")) throw new Exception("[Java] El periodo debe incluir texto (Ej. Sep-Dic 2026), no solo números.");

        LocalDate inicio, fin;
        try {
            inicio = LocalDate.parse(fechaInicioStr.trim());
            fin = LocalDate.parse(fechaFinStr.trim());
        } catch (DateTimeParseException | NullPointerException e) {
            throw new Exception("[Java] Formato de fecha inválido. Usa YYYY-MM-DD.");
        }
        if (!fin.isAfter(inicio)) throw new Exception("[Java] La fecha de fin debe ser posterior a la de inicio.");
        if (ChronoUnit.DAYS.between(inicio, fin) < 15) throw new Exception("[Java] El periodo debe durar al menos 15 días.");
    }
}
