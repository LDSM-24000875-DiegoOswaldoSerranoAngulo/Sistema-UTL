package app.utl.sistemaUTL.Model;

// Modelo de la tabla `plan_materia`: dice en qué cuatrimestre se lleva una
// materia dentro de un plan de estudio (por ejemplo, la materia 5 se lleva
// en el cuatrimestre 3 del plan 1). La llave primaria es plan + materia.
// Los nombres (nombrePlan y nombreMateria) solo se llenan al consultar,
// porque vienen de un JOIN; al guardar no se mandan.
// Solo guarda datos; no tiene lógica.

public class PlanMateria {
    private int idPlanEstudio;
    private int idMateria;
    private int cuatrimestre;
    private String nombrePlan;
    private String nombreMateria;

    public PlanMateria() {}
    public PlanMateria(int idPlanEstudio, int idMateria, int cuatrimestre) {
        this.idPlanEstudio = idPlanEstudio;
        this.idMateria = idMateria;
        this.cuatrimestre = cuatrimestre;
    }
    public PlanMateria(int idPlanEstudio, String nombrePlan, int idMateria, String nombreMateria, int cuatrimestre) {
        this(idPlanEstudio, idMateria, cuatrimestre);
        this.nombrePlan = nombrePlan;
        this.nombreMateria = nombreMateria;
    }

    public int getIdPlanEstudio() { return idPlanEstudio; }
    public void setIdPlanEstudio(int idPlanEstudio) { this.idPlanEstudio = idPlanEstudio; }
    public int getIdMateria() { return idMateria; }
    public void setIdMateria(int idMateria) { this.idMateria = idMateria; }
    public int getCuatrimestre() { return cuatrimestre; }
    public void setCuatrimestre(int cuatrimestre) { this.cuatrimestre = cuatrimestre; }
    public String getNombrePlan() { return nombrePlan; }
    public void setNombrePlan(String nombrePlan) { this.nombrePlan = nombrePlan; }
    public String getNombreMateria() { return nombreMateria; }
    public void setNombreMateria(String nombreMateria) { this.nombreMateria = nombreMateria; }

    // Formato "Plan X | Cuatrimestre 3 | Materia Y", útil para imprimir o llenar listas
    @Override
    public String toString() {
        String plan = (nombrePlan != null) ? nombrePlan : "plan " + idPlanEstudio;
        String materia = (nombreMateria != null) ? nombreMateria : "materia " + idMateria;
        return plan + " | Cuatrimestre " + cuatrimestre + " | " + materia;
    }
}