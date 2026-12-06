package app.utl.sistemaUTL.Model;

// Modelo de la tabla `edificio`: un edificio que pertenece a un campus
// (por ejemplo "Edificio A" de tipo Docencia en el Campus Central).
// Solo guarda datos; no tiene lógica.

public class Edificio {
    private int idEdificio;
    private String nombre;
    private String tipoEdificio; // Docencia, Laboratorios o Administrativo (puede ser null)
    private int idCampus;

    public Edificio() {}
    public Edificio(int idEdificio, String nombre, String tipoEdificio, int idCampus) {
        this.idEdificio = idEdificio;
        this.nombre = nombre;
        this.tipoEdificio = tipoEdificio;
        this.idCampus = idCampus;
    }

    public int getIdEdificio() { return idEdificio; }
    public void setIdEdificio(int idEdificio) { this.idEdificio = idEdificio; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getTipoEdificio() { return tipoEdificio; }
    public void setTipoEdificio(String tipoEdificio) { this.tipoEdificio = tipoEdificio; }
    public int getIdCampus() { return idCampus; }
    public void setIdCampus(int idCampus) { this.idCampus = idCampus; }

    // Formato "1 - Edificio A (Docencia) - campus 1", útil para imprimir o llenar listas
    @Override
    public String toString() {
        return idEdificio + " - " + nombre + " (" + (tipoEdificio == null ? "sin tipo" : tipoEdificio) + ") - campus " + idCampus;
    }
}