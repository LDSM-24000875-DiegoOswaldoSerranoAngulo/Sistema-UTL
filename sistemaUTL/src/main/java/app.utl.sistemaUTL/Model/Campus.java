package app.utl.sistemaUTL.Model;

public class Campus {
    private int idCampus;
    private String nombreCampus;

    public Campus() {}
    public Campus(int idCampus, String nombreCampus) {
        this.idCampus = idCampus;
        this.nombreCampus = nombreCampus;
    }

    public int getIdCampus() { return idCampus; }
    public void setIdCampus(int idCampus) { this.idCampus = idCampus; }
    public String getNombreCampus() { return nombreCampus; }
    public void setNombreCampus(String nombreCampus) { this.nombreCampus = nombreCampus; }

    @Override
    public String toString() { return idCampus + " - " + nombreCampus; }
}