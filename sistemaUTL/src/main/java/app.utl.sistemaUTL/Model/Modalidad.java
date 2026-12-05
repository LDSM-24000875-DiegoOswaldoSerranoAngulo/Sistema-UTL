package app.utl.sistemaUTL.Model;

public class Modalidad {
    private int idModalidad;
    private String nombreModalidad;

    public Modalidad() {}
    public Modalidad(int idModalidad, String nombreModalidad) {
        this.idModalidad = idModalidad;
        this.nombreModalidad = nombreModalidad;
    }

    public int getIdModalidad() { return idModalidad; }
    public void setIdModalidad(int idModalidad) { this.idModalidad = idModalidad; }
    public String getNombreModalidad() { return nombreModalidad; }
    public void setNombreModalidad(String nombreModalidad) { this.nombreModalidad = nombreModalidad; }

    @Override
    public String toString() { return idModalidad + " - " + nombreModalidad; }
}