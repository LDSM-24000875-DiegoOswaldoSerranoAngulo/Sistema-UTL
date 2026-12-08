package app.utl.sistemaUTL.Model;

import java.math.BigDecimal;

// Modelo de la tabla `inscripcion`: dice que un alumno está inscrito en una
// clase (una materia de un grupo) y, cuando ya hay, su calificación final.
// La llave primaria es alumno + clase.
//
// `aprobado` NO se manda al guardar: lo calcula MySQL (70 o más = aprobado,
// menos de 70 = reprobado, y null mientras no haya calificación).
// Los campos matricula, nombreAlumno, nombreMateria y nombreGrupo solo se
// llenan al consultar, porque vienen de un JOIN.
// Solo guarda datos; no tiene lógica.

public class Inscripcion {
    private int idAlumno;
    private int idClase;
    private BigDecimal calificacionFinal; // puede ser null (aún sin calificar)
    private Boolean aprobado;             // solo lectura, lo calcula MySQL
    private String matricula;
    private String nombreAlumno;
    private String nombreMateria;
    private String nombreGrupo;

    public Inscripcion() {}
    public Inscripcion(int idAlumno, int idClase, BigDecimal calificacionFinal) {
        this.idAlumno = idAlumno;
        this.idClase = idClase;
        this.calificacionFinal = calificacionFinal;
    }
    public Inscripcion(int idAlumno, String matricula, String nombreAlumno, int idClase,
                       String nombreMateria, String nombreGrupo, BigDecimal calificacionFinal, Boolean aprobado) {
        this(idAlumno, idClase, calificacionFinal);
        this.matricula = matricula;
        this.nombreAlumno = nombreAlumno;
        this.nombreMateria = nombreMateria;
        this.nombreGrupo = nombreGrupo;
        this.aprobado = aprobado;
    }

    public int getIdAlumno() { return idAlumno; }
    public void setIdAlumno(int idAlumno) { this.idAlumno = idAlumno; }
    public int getIdClase() { return idClase; }
    public void setIdClase(int idClase) { this.idClase = idClase; }
    public BigDecimal getCalificacionFinal() { return calificacionFinal; }
    public void setCalificacionFinal(BigDecimal calificacionFinal) { this.calificacionFinal = calificacionFinal; }
    public Boolean getAprobado() { return aprobado; }
    public void setAprobado(Boolean aprobado) { this.aprobado = aprobado; }
    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }
    public String getNombreAlumno() { return nombreAlumno; }
    public void setNombreAlumno(String nombreAlumno) { this.nombreAlumno = nombreAlumno; }
    public String getNombreMateria() { return nombreMateria; }
    public void setNombreMateria(String nombreMateria) { this.nombreMateria = nombreMateria; }
    public String getNombreGrupo() { return nombreGrupo; }
    public void setNombreGrupo(String nombreGrupo) { this.nombreGrupo = nombreGrupo; }

    // Formato "Alumno 1 | Clase 2 | calificación 85.50 (aprobado)", útil para imprimir
    @Override
    public String toString() {
        String alumno = (matricula != null) ? matricula : "alumno " + idAlumno;
        String clase = (nombreMateria != null) ? nombreMateria : "clase " + idClase;
        String nota = (calificacionFinal == null) ? "sin calificar"
                : calificacionFinal + (Boolean.TRUE.equals(aprobado) ? " (aprobado)" : " (reprobado)");
        return alumno + " | " + clase + " | " + nota;
    }
}