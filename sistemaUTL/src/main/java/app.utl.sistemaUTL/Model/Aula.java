package app.utl.sistemaUTL.Model;

// Modelo de la tabla `aula`: un salón, laboratorio o auditorio que pertenece
// a un edificio (por ejemplo, el aula "A-101" del edificio 1).
// Solo guarda datos; no tiene lógica.

public class Aula {
    private int idAula;
    private String numeroAula;
    private String tipoAula; // Salon, Laboratorio de computo o Auditorio (puede ser null)
    private int idEdificio;

    public Aula() {}
    public Aula(int idAula, String numeroAula, String tipoAula, int idEdificio) {
        this.idAula = idAula;
        this.numeroAula = numeroAula;
        this.tipoAula = tipoAula;
        this.idEdificio = idEdificio;
    }

    public int getIdAula() { return idAula; }
    public void setIdAula(int idAula) { this.idAula = idAula; }
    public String getNumeroAula() { return numeroAula; }
    public void setNumeroAula(String numeroAula) { this.numeroAula = numeroAula; }
    public String getTipoAula() { return tipoAula; }
    public void setTipoAula(String tipoAula) { this.tipoAula = tipoAula; }
    public int getIdEdificio() { return idEdificio; }
    public void setIdEdificio(int idEdificio) { this.idEdificio = idEdificio; }

    // Formato "1 - A-101 (Salon) - edificio 1", útil para imprimir o llenar listas
    @Override
    public String toString() {
        return idAula + " - " + numeroAula + " (" + (tipoAula == null ? "sin tipo" : tipoAula) + ") - edificio " + idEdificio;
    }
}