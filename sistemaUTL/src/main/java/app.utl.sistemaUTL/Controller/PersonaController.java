package app.utl.sistemaUTL.Controller;

import app.utl.sistemaUTL.Model.Persona;
import app.utl.sistemaUTL.Service.PersonaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "api/v1/persona")
public class PersonaController {

    private final PersonaService service = new PersonaService();

    // GET api/v1/persona -> lista los usuarios activos (nunca devuelve la contraseña)
    @GetMapping("")
    public ResponseEntity<List<Persona>> getAll() throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.listar());
    }

    // GET api/v1/persona/3 -> un usuario por id
    @GetMapping("/{id}")
    public ResponseEntity<Persona> getById(@PathVariable int id) throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(service.obtener(id));
    }

    // POST api/v1/persona
    // body: {"correo": "alumno@utl.edu.mx", "contrasenia": "Clave1234", "idRol": 4, "idAlumno": 1}
    // Solo UNO de idAspirante, idAlumno, idProfesor e idAdministrativo debe venir con valor.
    // La contraseña viaja en texto en la petición, pero el Service la cifra antes de guardarla.
    @PostMapping("")
    public ResponseEntity<Map<String, String>> create(@RequestBody Persona p) throws Exception {
        service.guardar(p.getCorreo(), p.getContrasenia(), p.getIdRol(),
                p.getIdAspirante(), p.getIdAlumno(), p.getIdProfesor(), p.getIdAdministrativo());
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("mensaje", "Usuario creado correctamente."));
    }

    // PUT api/v1/persona/3  con el mismo body del POST pero sin contraseña
    // (sirve también para convertir un aspirante en alumno: idAlumno con valor, los demás ids en null y el rol Alumno)
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> update(@PathVariable int id, @RequestBody Persona p) throws Exception {
        service.actualizar(id, p.getCorreo(), p.getIdRol(),
                p.getIdAspirante(), p.getIdAlumno(), p.getIdProfesor(), p.getIdAdministrativo());
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("mensaje", "Usuario actualizado correctamente."));
    }

    // PUT api/v1/persona/3/contrasenia  con body {"contrasenia": "NuevaClave456"}
    @PutMapping("/{id}/contrasenia")
    public ResponseEntity<Map<String, String>> changePassword(@PathVariable int id, @RequestBody Persona p) throws Exception {
        service.cambiarContrasenia(id, p.getContrasenia());
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("mensaje", "Contraseña actualizada correctamente."));
    }

    // DELETE api/v1/persona/3 -> borrado lógico
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable int id) throws Exception {
        service.eliminar(id);
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("mensaje", "Usuario eliminado correctamente."));
    }
}