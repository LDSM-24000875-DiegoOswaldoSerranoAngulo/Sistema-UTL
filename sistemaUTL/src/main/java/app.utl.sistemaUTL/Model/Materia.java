package app.utl.sistemaUTL.Model;

public class Materia {
    private int idMateria;
    private String nombreMateria;
    private String tipoMateria;

    public Materia() {}
    public Materia(int idMateria, String nombreMateria, String tipoMateria) {
        this.idMateria = idMateria;
        this.nombreMateria = nombreMateria;
        this.tipoMateria = tipoMateria;
    }

    public int getIdMateria() { return idMateria; }
    public void setIdMateria(int idMateria) { this.idMateria = idMateria; }
    public String getNombreMateria() { return nombreMateria; }
    public void setNombreMateria(String nombreMateria) { this.nombreMateria = nombreMateria; }
    public String getTipoMateria() { return tipoMateria; }
    public void setTipoMateria(String tipoMateria) { this.tipoMateria = tipoMateria; }

    @Override
    public String toString() { return idMateria + " - " + nombreMateria + " [" + (tipoMateria != null ? tipoMateria : "Sin tipo") + "]"; }
}
