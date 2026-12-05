package app.utl.sistemaUTL.Model;

public class PlanEstudio {
    private int idPlanEstudio;
    private String nombrePlan;
    private int anio;

    public PlanEstudio() {}
    public PlanEstudio(int idPlanEstudio, String nombrePlan, int anio) {
        this.idPlanEstudio = idPlanEstudio;
        this.nombrePlan = nombrePlan;
        this.anio = anio;
    }

    public int getIdPlanEstudio() { return idPlanEstudio; }
    public void setIdPlanEstudio(int idPlanEstudio) { this.idPlanEstudio = idPlanEstudio; }
    public String getNombrePlan() { return nombrePlan; }
    public void setNombrePlan(String nombrePlan) { this.nombrePlan = nombrePlan; }
    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }

    @Override
    public String toString() { return idPlanEstudio + " - " + nombrePlan + " (" + anio + ")"; }
}