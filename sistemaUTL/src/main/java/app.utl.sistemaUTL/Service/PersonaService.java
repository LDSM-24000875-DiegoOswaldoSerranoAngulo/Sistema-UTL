package app.utl.sistemaUTL.Service;

import app.utl.sistemaUTL.DAO.PersonaDAO;
import app.utl.sistemaUTL.Model.Persona;
import java.util.List;

/**
 * Reglas de la aplicación para `persona` (las cuentas de acceso).
 * Valida lo básico en Java antes de ir a MySQL (respuesta más rápida);
 * el procedimiento vuelve a validar y además revisa que el rol y la persona
 * ligada existan, que el rol coincida con el tipo de persona y que no haya
 * duplicados.
 *
 * Aquí es donde la contraseña se cifra: el DOA y MySQL nunca ven el texto.
 */
public class PersonaService {
    private final PersonaDAO dao = new PersonaDAO();

    /**
     * Da de alta un usuario. Solo UNO de idAspirante, idAlumno, idProfesor e
     * idAdministrativo debe traer valor; los otros tres van en null.
     */
    public void guardar(String correo, String contrasenia, int idRol,
                        Integer idAspirante, Integer idAlumno, Integer idProfesor, Integer idAdministrativo) throws Exception {
        validarCorreo(correo);
        validarContrasenia(contrasenia);
        validarRolYLigas(idRol, idAspirante, idAlumno, idProfesor, idAdministrativo);
        String hash = PasswordUtil.cifrar(contrasenia);
        dao.crear(new Persona(0, correo.trim(), hash, idRol, idAspirante, idAlumno, idProfesor, idAdministrativo)); // id 0: lo genera MySQL
    }

    public List<Persona> listar() throws Exception { return dao.listar(); }

    /** Busca un usuario por id; lanza error si no existe. */
    public Persona obtener(int id) throws Exception {
        validarId(id);
        Persona persona = dao.obtener(id);
        if (persona == null) throw new Exception("El usuario no existe o está inactivo.");
        return persona;
    }

    /**
     * Cambia correo, rol y a quién está ligado el usuario (no cambia la contraseña).
     * Para convertir un aspirante en alumno: idAlumno con valor, los demás en null
     * y el rol de Alumno.
     */
    public void actualizar(int id, String correo, int idRol,
                           Integer idAspirante, Integer idAlumno, Integer idProfesor, Integer idAdministrativo) throws Exception {
        validarId(id);
        validarCorreo(correo);
        validarRolYLigas(idRol, idAspirante, idAlumno, idProfesor, idAdministrativo);
        dao.actualizar(new Persona(id, correo.trim(), null, idRol, idAspirante, idAlumno, idProfesor, idAdministrativo));
    }

    /** Cambia la contraseña de un usuario (se cifra antes de guardar). */
    public void cambiarContrasenia(int id, String nuevaContrasenia) throws Exception {
        validarId(id);
        validarContrasenia(nuevaContrasenia);
        dao.cambiarContrasenia(id, PasswordUtil.cifrar(nuevaContrasenia));
    }

    public void eliminar(int id) throws Exception {
        validarId(id);
        dao.eliminar(id);
    }

    private void validarId(int id) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID del usuario debe ser mayor a 0.");
    }

    /** Validaciones del correo. El prefijo "[Java]" indica que el error salió de aquí y no de MySQL. */
    private void validarCorreo(String correo) throws Exception {
        if (correo == null || correo.trim().isEmpty()) throw new Exception("[Java] El correo es obligatorio.");
        String limpio = correo.trim();
        if (limpio.length() > 60) throw new Exception("[Java] El correo no puede pasar de 60 caracteres.");
        if (!limpio.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) throw new Exception("[Java] El correo no tiene un formato válido (ejemplo: nombre@dominio.com).");
    }

    /**
     * Reglas de la contraseña en texto plano (se revisan ANTES de cifrar, porque
     * ya cifrada no se puede saber si era débil): de 8 a 64 caracteres, sin
     * espacios, con al menos una letra y un número.
     */
    private void validarContrasenia(String contrasenia) throws Exception {
        if (contrasenia == null || contrasenia.isEmpty()) throw new Exception("[Java] La contraseña es obligatoria.");
        if (contrasenia.length() < 8) throw new Exception("[Java] La contraseña debe tener al menos 8 caracteres.");
        if (contrasenia.length() > 64) throw new Exception("[Java] La contraseña no puede pasar de 64 caracteres.");
        if (contrasenia.contains(" ")) throw new Exception("[Java] La contraseña no puede llevar espacios.");
        if (!contrasenia.matches(".*[A-Za-z].*")) throw new Exception("[Java] La contraseña debe llevar al menos una letra.");
        if (!contrasenia.matches(".*[0-9].*")) throw new Exception("[Java] La contraseña debe llevar al menos un número.");
    }

    /** El rol debe ser válido y el usuario debe estar ligado a UNA sola persona. */
    private void validarRolYLigas(int idRol, Integer idAspirante, Integer idAlumno, Integer idProfesor, Integer idAdministrativo) throws Exception {
        if (idRol <= 0) throw new Exception("[Java] Debes seleccionar un rol válido.");

        int ligas = 0;
        if (idAspirante != null) { ligas++; if (idAspirante <= 0) throw new Exception("[Java] El aspirante seleccionado no es válido."); }
        if (idAlumno != null) { ligas++; if (idAlumno <= 0) throw new Exception("[Java] El alumno seleccionado no es válido."); }
        if (idProfesor != null) { ligas++; if (idProfesor <= 0) throw new Exception("[Java] El profesor seleccionado no es válido."); }
        if (idAdministrativo != null) { ligas++; if (idAdministrativo <= 0) throw new Exception("[Java] El administrativo seleccionado no es válido."); }
        if (ligas != 1) throw new Exception("[Java] El usuario debe estar ligado a uno solo: aspirante, alumno, profesor o administrativo.");
    }
}