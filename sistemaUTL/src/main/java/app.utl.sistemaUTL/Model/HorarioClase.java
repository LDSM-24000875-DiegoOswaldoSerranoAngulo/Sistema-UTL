package app.utl.sistemaUTL.Model;

import java.sql.Time;

public class HorarioClase {
    private int idHorario;
    private int idClase;
    private int idAula;
    private String diaSemana;
    private Time horaInicio;
    private Time horaFin;

    public HorarioClase() {}

    public HorarioClase(int idHorario, int idClase, int idAula, String diaSemana,
                        Time horaInicio, Time horaFin) {
        this.idHorario = idHorario;
        this.idClase = idClase;
        this.idAula = idAula;
        this.diaSemana = diaSemana;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }

    public int getIdHorario() { return idHorario; }
    public void setIdHorario(int idHorario) { this.idHorario = idHorario; }

    public int getIdClase() { return idClase; }
    public void setIdClase(int idClase) { this.idClase = idClase; }

    public int getIdAula() { return idAula; }
    public void setIdAula(int idAula) { this.idAula = idAula; }

    public String getDiaSemana() { return diaSemana; }
    public void setDiaSemana(String diaSemana) { this.diaSemana = diaSemana; }

    public Time getHoraInicio() { return horaInicio; }
    public void setHoraInicio(Time horaInicio) { this.horaInicio = horaInicio; }

    public Time getHoraFin() { return horaFin; }
    public void setHoraFin(Time horaFin) { this.horaFin = horaFin; }

    @Override
    public String toString() {
        return diaSemana + " (" + horaInicio + " a " + horaFin + ")";
    }
}