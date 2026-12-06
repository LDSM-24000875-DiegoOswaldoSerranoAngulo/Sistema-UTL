package app.utl.sistemaUTL.Model;

import java.sql.Timestamp;

// Modelo de la tabla `persona`: la cuenta de acceso al sistema. Cada cuenta
// tiene un correo, un rol y está ligada a UNA sola persona: un aspirante, un
// alumno, un profesor o un administrativo (los otros tres ids quedan en null).
// La contraseña solo se usa al guardar y siempre va cifrada (hash), nunca en
// texto. Al consultar (listar y obtener) MySQL no la devuelve, así que
// `contrasenia` queda en null.
// Solo guarda datos; no tiene lógica.

public class Persona {
    private int idPersona;
    private String correo;
    private String contrasenia; // hash; solo se llena al crear
    private int idRol;
    private Integer idAspirante;       // Integer porque puede ser null
    private Integer idAlumno;
    private Integer idProfesor;
    private Integer idAdministrativo;
    private Timestamp ultimoAcceso;

    public Persona() {}
    public Persona(int idPersona, String correo, String contrasenia, int idRol,
                   Integer idAspirante, Integer idAlumno, Integer idProfesor, Integer idAdministrativo) {
        this.idPersona = idPersona;
        this.correo = correo;
        this.contrasenia = contrasenia;
        this.idRol = idRol;
        this.idAspirante = idAspirante;
        this.idAlumno = idAlumno;
        this.idProfesor = idProfesor;
        this.idAdministrativo = idAdministrativo;
    }

    public int getIdPersona() { return idPersona; }
    public void setIdPersona(int idPersona) { this.idPersona = idPersona; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public String getContrasenia() { return contrasenia; }
    public void setContrasenia(String contrasenia) { this.contrasenia = contrasenia; }
    public int getIdRol() { return idRol; }
    public void setIdRol(int idRol) { this.idRol = idRol; }
    public Integer getIdAspirante() { return idAspirante; }
    public void setIdAspirante(Integer idAspirante) { this.idAspirante = idAspirante; }
    public Integer getIdAlumno() { return idAlumno; }
    public void setIdAlumno(Integer idAlumno) { this.idAlumno = idAlumno; }
    public Integer getIdProfesor() { return idProfesor; }
    public void setIdProfesor(Integer idProfesor) { this.idProfesor = idProfesor; }
    public Integer getIdAdministrativo() { return idAdministrativo; }
    public void setIdAdministrativo(Integer idAdministrativo) { this.idAdministrativo = idAdministrativo; }
    public Timestamp getUltimoAcceso() { return ultimoAcceso; }
    public void setUltimoAcceso(Timestamp ultimoAcceso) { this.ultimoAcceso = ultimoAcceso; }

    // Formato "1 - correo@dominio.com (rol 4) - alumno 7". No imprime la contraseña.
    @Override
    public String toString() {
        String ligadoA;
        if (idAspirante != null) ligadoA = "aspirante " + idAspirante;
        else if (idAlumno != null) ligadoA = "alumno " + idAlumno;
        else if (idProfesor != null) ligadoA = "profesor " + idProfesor;
        else if (idAdministrativo != null) ligadoA = "administrativo " + idAdministrativo;
        else ligadoA = "sin persona";
        return idPersona + " - " + correo + " (rol " + idRol + ") - " + ligadoA;
    }
}