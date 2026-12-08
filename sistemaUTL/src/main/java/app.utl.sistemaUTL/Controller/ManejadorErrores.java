package app.utl.sistemaUTL.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.sql.SQLException;
import java.util.Map;

/**
 * Convierte los errores de los Service y de MySQL en respuestas JSON con el
 * mensaje claro, para que quien llame al endpoint vea qué salió mal
 * (por ejemplo {"error": "[Java] El nombre del rol es obligatorio."}).
 *
 * Sin esta clase, Spring responde solo "500 Internal Server Error" y el mensaje se pierde.
 *
 * Está limitada con assignableTypes a los controllers de las tablas listadas de aqui, para
 * no cambiar cómo responden los controllers de los demás. Si el equipo decide
 * usar un manejador de errores global, se quita assignableTypes (o se borra la clase).
 */
@RestControllerAdvice(assignableTypes = {
        RolController.class,
        GuiaEstudioController.class,
        EdificioController.class,
        AulaController.class,
        CarreraController.class,
        PlanMateriaController.class,
        PersonaController.class,
        InscripcionController.class,
        MateriaController.class,
        PeriodoEscolarController.class,
        PlanEstudioController.class
})
public class ManejadorErrores {

    // Errores de los procedimientos (SIGNAL SQLSTATE '45000') = datos inválidos, duplicados o no existe.
    // Cualquier otro SQLException (conexión caída, etc.) es un fallo del servidor y no se muestra su detalle.
    @ExceptionHandler(SQLException.class)
    public ResponseEntity<Map<String, String>> manejarSql(SQLException e) {
        if ("45000".equals(e.getSQLState())) {
            return error(estadoSegunMensaje(e.getMessage()), e.getMessage());
        }
        e.printStackTrace();
        return error(HttpStatus.INTERNAL_SERVER_ERROR, "Error al comunicarse con la base de datos.");
    }

    // Errores de validación lanzados por los Service (los que llevan "[Java]" y los de "no existe")
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> manejarValidacion(Exception e) {
        return error(estadoSegunMensaje(e.getMessage()), e.getMessage());
    }

    // JSON mal escrito o con tipos incorrectos en el body
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, String>> manejarJsonInvalido(HttpMessageNotReadableException e) {
        return error(HttpStatus.BAD_REQUEST, "El cuerpo de la petición no es un JSON válido.");
    }

    // Un id en la URL que no es número (por ejemplo api/v1/rol/abc)
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Map<String, String>> manejarParametroInvalido(MethodArgumentTypeMismatchException e) {
        return error(HttpStatus.BAD_REQUEST, "Un parámetro de la URL no tiene el formato correcto (se esperaba un número).");
    }

    // Errores inesperados del propio código (por ejemplo un NullPointerException): 500 sin detalles internos
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> manejarInesperado(RuntimeException e) {
        e.printStackTrace();
        return error(HttpStatus.INTERNAL_SERVER_ERROR, "Error interno del servidor.");
    }

    // Si el mensaje dice que algo no existe, es 404; cualquier otro error de datos es 400
    private HttpStatus estadoSegunMensaje(String mensaje) {
        if (mensaje != null && (mensaje.contains("no existe") || mensaje.contains("no está asignada"))) {
            return HttpStatus.NOT_FOUND;
        }
        return HttpStatus.BAD_REQUEST;
    }

    private ResponseEntity<Map<String, String>> error(HttpStatus estado, String mensaje) {
        return ResponseEntity.status(estado).body(Map.of("error", mensaje == null ? "Error desconocido." : mensaje));
    }
}