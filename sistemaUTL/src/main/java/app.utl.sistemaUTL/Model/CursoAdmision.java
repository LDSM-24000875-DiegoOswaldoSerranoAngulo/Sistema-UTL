package app.utl.sistemaUTL.Model;

import java.sql.Date;

public class CursoAdmision {
    private int idCursoAdmision;
    private String tipoCurso;
    private Date fechaInicio;
    private Date fechaFin;
    private int idMateria;
    private int idProfesor;
    private int idAula;
    private int idPeriodo;

    public CursoAdmision() {}

    public CursoAdmision(int idCursoAdmision, String tipoCurso, Date fechaInicio, Date fechaFin,
                         int idMateria, int idProfesor, int idAula, int idPeriodo) {
        this.idCursoAdmision = idCursoAdmision;
        this.tipoCurso = tipoCurso;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.idMateria = idMateria;
        this.idProfesor = idProfesor;
        this.idAula = idAula;
        this.idPeriodo = idPeriodo;
    }

    public int getIdCursoAdmision() { return idCursoAdmision; }
    public void setIdCursoAdmision(int idCursoAdmision) { this.idCursoAdmision = idCursoAdmision; }

    public String getTipoCurso() { return tipoCurso; }
    public void setTipoCurso(String tipoCurso) { this.tipoCurso = tipoCurso; }

    public Date getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(Date fechaInicio) { this.fechaInicio = fechaInicio; }

    public Date getFechaFin() { return fechaFin; }
    public void setFechaFin(Date fechaFin) { this.fechaFin = fechaFin; }

    public int getIdMateria() { return idMateria; }
    public void setIdMateria(int idMateria) { this.idMateria = idMateria; }

    public int getIdProfesor() { return idProfesor; }
    public void setIdProfesor(int idProfesor) { this.idProfesor = idProfesor; }

    public int getIdAula() { return idAula; }
    public void setIdAula(int idAula) { this.idAula = idAula; }

    public int getIdPeriodo() { return idPeriodo; }
    public void setIdPeriodo(int idPeriodo) { this.idPeriodo = idPeriodo; }

    @Override
    public String toString() {
        return tipoCurso + " (" + fechaInicio + " a " + fechaFin + ")";
    }
}