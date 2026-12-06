package app.utl.sistemaUTL.Model;

// Modelo de la tabla `guia_estudio`: un tema de estudio de un área
// (por ejemplo, área "Matemáticas", tema "Ecuaciones de primer grado").
// Solo guarda datos; no tiene lógica.

public class GuiaEstudio {
    private int idGuiaEstudio;
    private String area;
    private String tema;

    public GuiaEstudio() {}
    public GuiaEstudio(int idGuiaEstudio, String area, String tema) {
        this.idGuiaEstudio = idGuiaEstudio;
        this.area = area;
        this.tema = tema;
    }

    public int getIdGuiaEstudio() { return idGuiaEstudio; }
    public void setIdGuiaEstudio(int idGuiaEstudio) { this.idGuiaEstudio = idGuiaEstudio; }
    public String getArea() { return area; }
    public void setArea(String area) { this.area = area; }
    public String getTema() { return tema; }
    public void setTema(String tema) { this.tema = tema; }

    // Formato "1 - Matemáticas: Ecuaciones de primer grado", útil para imprimir o llenar listas
    @Override
    public String toString() { return idGuiaEstudio + " - " + area + ": " + tema; }
}