package app.utl.sistemaUTL.Service;

import app.utl.sistemaUTL.DOA.HorarioClaseDOA;
import app.utl.sistemaUTL.DOA.IOperacionesCrud;
import app.utl.sistemaUTL.Model.HorarioClase;

import java.sql.Time;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Set;

public class HorarioClaseService {
    private static final Set<String> DIAS_VALIDOS = Set.of(
            "Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado"
    );

    private final IOperacionesCrud<HorarioClase> dao;

    public HorarioClaseService() {
        this.dao = new HorarioClaseDOA();
    }

    public HorarioClaseService(IOperacionesCrud<HorarioClase> dao) {
        this.dao = dao;
    }

    public int guardar(int idClase, int idAula, String diaSemana, String horaInicioStr, String horaFinStr) throws Exception {
        validar(idClase, idAula, diaSemana, horaInicioStr, horaFinStr);
        HorarioClase horario = new HorarioClase(
                0, idClase, idAula, diaSemana.trim(),
                Time.valueOf(LocalTime.parse(horaInicioStr.trim())),
                Time.valueOf(LocalTime.parse(horaFinStr.trim()))
        );
        return dao.crear(horario);
    }

    public List<HorarioClase> listar() throws Exception {
        return dao.listar();
    }

    public HorarioClase obtenerPorId(int id) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID del horario debe ser mayor a 0.");
        return dao.obtenerPorId(id);
    }

    public void actualizar(int id, int idClase, int idAula, String diaSemana, String horaInicioStr, String horaFinStr) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID del horario debe ser mayor a 0.");
        validar(idClase, idAula, diaSemana, horaInicioStr, horaFinStr);
        HorarioClase horario = new HorarioClase(
                id, idClase, idAula, diaSemana.trim(),
                Time.valueOf(LocalTime.parse(horaInicioStr.trim())),
                Time.valueOf(LocalTime.parse(horaFinStr.trim()))
        );
        dao.actualizar(horario);
    }

    public void eliminar(int id) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID del horario debe ser mayor a 0.");
        dao.eliminar(id);
    }

    private void validar(int idClase, int idAula, String diaSemana, String horaInicioStr, String horaFinStr) throws Exception {
        if (idClase <= 0 || idAula <= 0) {
            throw new Exception("[Java] Debes seleccionar una clase y un aula válidas.");
        }
        if (diaSemana == null || !DIAS_VALIDOS.contains(diaSemana.trim())) {
            throw new Exception("[Java] El día debe ser: Lunes, Martes, Miercoles, Jueves, Viernes o Sabado.");
        }
        LocalTime inicio, fin;
        try {
            inicio = LocalTime.parse(horaInicioStr.trim());
            fin = LocalTime.parse(horaFinStr.trim());
        } catch (DateTimeParseException | NullPointerException e) {
            throw new Exception("[Java] Formato de hora inválido. Usa HH:MM o HH:MM:SS.");
        }
        if (!fin.isAfter(inicio)) {
            throw new Exception("[Java] La hora de fin debe ser posterior a la hora de inicio.");
        }
    }
}