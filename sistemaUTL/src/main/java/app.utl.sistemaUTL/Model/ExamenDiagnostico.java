package app.utl.sistemaUTL.Model;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Time;

public class ExamenDiagnostico {
    private int idDiagnostico;
    private Date fechaExamen;
    private Time horaInicio;
    private Time horaFin;
    private BigDecimal calificacion;
    private int idAspirante;
    private int idAula;

    public ExamenDiagnostico() {}

    public ExamenDiagnostico(int idDiagnostico, Date fechaExamen, Time horaInicio, Time horaFin,
                             BigDecimal calificacion, int idAspirante, int idAula) {
        this.idDiagnostico = idDiagnostico;
        this.fechaExamen = fechaExamen;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.calificacion = calificacion;
        this.idAspirante = idAspirante;
        this.idAula = idAula;
    }

    public int getIdDiagnostico() { return idDiagnostico; }
    public void setIdDiagnostico(int idDiagnostico) { this.idDiagnostico = idDiagnostico; }

    public Date getFechaExamen() { return fechaExamen; }
    public void setFechaExamen(Date fechaExamen) { this.fechaExamen = fechaExamen; }

    public Time getHoraInicio() { return horaInicio; }
    public void setHoraInicio(Time horaInicio) { this.horaInicio = horaInicio; }

    public Time getHoraFin() { return horaFin; }
    public void setHoraFin(Time horaFin) { this.horaFin = horaFin; }

    public BigDecimal getCalificacion() { return calificacion; }
    public void setCalificacion(BigDecimal calificacion) { this.calificacion = calificacion; }

    public int getIdAspirante() { return idAspirante; }
    public void setIdAspirante(int idAspirante) { this.idAspirante = idAspirante; }

    public int getIdAula() { return idAula; }
    public void setIdAula(int idAula) { this.idAula = idAula; }

    @Override
    public String toString() {
        return "Examen " + fechaExamen + " (" + horaInicio + " a " + horaFin + ")";
    }
}