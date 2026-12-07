package app.utl.sistemaUTL.Model;

public class Clase {
    private int idClase;
    private int idGrupo;
    private int idMateria;
    private int idProfesor;

    public Clase() {}

    public Clase(int idClase, int idGrupo, int idMateria, int idProfesor) {
        this.idClase = idClase;
        this.idGrupo = idGrupo;
        this.idMateria = idMateria;
        this.idProfesor = idProfesor;
    }

    public int getIdClase() { return idClase; }
    public void setIdClase(int idClase) { this.idClase = idClase; }

    public int getIdGrupo() { return idGrupo; }
    public void setIdGrupo(int idGrupo) { this.idGrupo = idGrupo; }

    public int getIdMateria() { return idMateria; }
    public void setIdMateria(int idMateria) { this.idMateria = idMateria; }

    public int getIdProfesor() { return idProfesor; }
    public void setIdProfesor(int idProfesor) { this.idProfesor = idProfesor; }

    @Override
    public String toString() {
        return "Clase #" + idClase + " (Grupo " + idGrupo + ")";
    }
}