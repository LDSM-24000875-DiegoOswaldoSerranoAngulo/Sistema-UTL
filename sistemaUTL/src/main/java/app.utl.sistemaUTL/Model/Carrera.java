package app.utl.sistemaUTL.Model;

import java.math.BigDecimal;

// Modelo de la tabla `carrera`: una carrera que se imparte en un campus y en
// una modalidad (por ejemplo, "TSU en Desarrollo de Software" en el Campus
// Central, modalidad Presencial). El plan de estudio es opcional.
// Solo guarda datos; no tiene lógica.

public class Carrera {
    private int idCarrera;
    private String nombreCarrera;
    private BigDecimal duracionAnios; // Ej: 2.0 (TSU), 3.8 (Ing)
    private int idCampus;
    private int idModalidad;
    private Integer idPlanEstudio; // Integer y no int porque puede ser null

    public Carrera() {}
    public Carrera(int idCarrera, String nombreCarrera, BigDecimal duracionAnios,
                   int idCampus, int idModalidad, Integer idPlanEstudio) {
        this.idCarrera = idCarrera;
        this.nombreCarrera = nombreCarrera;
        this.duracionAnios = duracionAnios;
        this.idCampus = idCampus;
        this.idModalidad = idModalidad;
        this.idPlanEstudio = idPlanEstudio;
    }

    public int getIdCarrera() { return idCarrera; }
    public void setIdCarrera(int idCarrera) { this.idCarrera = idCarrera; }
    public String getNombreCarrera() { return nombreCarrera; }
    public void setNombreCarrera(String nombreCarrera) { this.nombreCarrera = nombreCarrera; }
    public BigDecimal getDuracionAnios() { return duracionAnios; }
    public void setDuracionAnios(BigDecimal duracionAnios) { this.duracionAnios = duracionAnios; }
    public int getIdCampus() { return idCampus; }
    public void setIdCampus(int idCampus) { this.idCampus = idCampus; }
    public int getIdModalidad() { return idModalidad; }
    public void setIdModalidad(int idModalidad) { this.idModalidad = idModalidad; }
    public Integer getIdPlanEstudio() { return idPlanEstudio; }
    public void setIdPlanEstudio(Integer idPlanEstudio) { this.idPlanEstudio = idPlanEstudio; }

    // Formato "1 - TSU en Software (2.0 años) - campus 1, modalidad 1, plan 3"
    @Override
    public String toString() {
        return idCarrera + " - " + nombreCarrera + " (" + duracionAnios + " años) - campus " + idCampus
                + ", modalidad " + idModalidad + ", plan " + (idPlanEstudio == null ? "sin plan" : idPlanEstudio);
    }
}