package app.utl.sistemaUTL.Model;

public class Grupo {
    private int idGrupo;
    private String nombreGrupo;
    private int cuatrimestre;
    private int idCarrera;
    private int idPeriodo;

    public Grupo() {}

    public Grupo(int idGrupo, String nombreGrupo, int cuatrimestre, int idCarrera, int idPeriodo) {
        this.idGrupo = idGrupo;
        this.nombreGrupo = nombreGrupo;
        this.cuatrimestre = cuatrimestre;
        this.idCarrera = idCarrera;
        this.idPeriodo = idPeriodo;
    }

    public int getIdGrupo() { return idGrupo; }
    public void setIdGrupo(int idGrupo) { this.idGrupo = idGrupo; }

    public String getNombreGrupo() { return nombreGrupo; }
    public void setNombreGrupo(String nombreGrupo) { this.nombreGrupo = nombreGrupo; }

    public int getCuatrimestre() { return cuatrimestre; }
    public void setCuatrimestre(int cuatrimestre) { this.cuatrimestre = cuatrimestre; }

    public int getIdCarrera() { return idCarrera; }
    public void setIdCarrera(int idCarrera) { this.idCarrera = idCarrera; }

    public int getIdPeriodo() { return idPeriodo; }
    public void setIdPeriodo(int idPeriodo) { this.idPeriodo = idPeriodo; }

    @Override
    public String toString() {
        return nombreGrupo + " (Cuatrimestre " + cuatrimestre + ")";
    }
}