# Sistema UTL

API REST para administrar información relacionada con los procesos escolares de la Universidad Tecnológica de León (UTL). Incluye operaciones para consultar y gestionar distintos registros académicos y administrativos mediante endpoints HTTP, conectados a una base de datos MySQL.

## Requisitos

- Java JDK 21
- MySQL Server y MySQL Workbench 8.0 o superior
- Conexión a MySQL en el puerto `3306`
- Maven (opcional, el proyecto incluye Maven Wrapper)
- Postman u otra herramienta para probar los endpoints (opcional)

El proyecto utiliza Spring Boot `4.2.0`. Las dependencias se descargan con Maven al compilar o ejecutar el proyecto.

## Instalación rápida

1. Clona el repositorio y entra a la carpeta del proyecto:

   ```bash
   git clone <URL-DEL-REPOSITORIO>
   cd Sistema-UTL/sistemaUTL
   ```

2. Crea la base de datos e importa el script SQL del proyecto en MySQL. El script debe incluir las tablas, relaciones y procedimientos almacenados que utiliza la API.

   > El ZIP revisado no incluye el archivo SQL. Solicita al equipo la versión correcta del script antes de continuar.

3. Abre `src/main/resources/application.properties` y configura las credenciales de MySQL. El archivo utiliza estas propiedades:

   ```properties
   db.url=jdbc:mysql://localhost:3306/UTL?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Mexico_City
   db.user=root
   db.password=
   ```

   Cambia el usuario, la contraseña y la base de datos si tu instalación utiliza valores diferentes. No compartas contraseñas reales en el repositorio.

4. Ejecuta la aplicación desde la carpeta `sistemaUTL`:

   **Windows (CMD):**

   ```bat
   mvnw.cmd spring-boot:run
   ```

   **Linux o macOS:**

   ```bash
   ./mvnw spring-boot:run
   ```

5. Cuando la aplicación esté iniciada, prueba los endpoints desde Postman usando la dirección base:

   ```text
   http://localhost:8080
   ```
Los pasos completos están en [INSTALACION.md](INSTALACION.md).

## Uso básico

La API utiliza rutas bajo el prefijo `/api/v1`. Por ejemplo, para consultar las personas registradas:

```http
GET http://localhost:8080/api/v1/persona
```

Para consultar una persona por su identificador:

```http
GET http://localhost:8080/api/v1/persona/1
```

Para crear, actualizar o eliminar registros, envía la petición HTTP correspondiente y el JSON que requiera el recurso. Los campos obligatorios dependen de cada entidad y de sus relaciones en la base de datos.

### Endpoints disponibles

Todas las rutas de la tabla se agregan a `http://localhost:8080`.

| Recurso | Ruta | Operaciones implementadas |
|---|---|---|
| Aula | `/api/v1/aula` | GET lista, GET por ID, POST, PUT por ID, DELETE por ID |
| Campus | `/api/v1/campus` | GET lista |
| Carrera | `/api/v1/carrera` | GET lista, GET por ID, POST, PUT por ID, DELETE por ID |
| Clase | `/api/v1/clase` | GET lista, GET por ID, POST, PUT por ID, DELETE por ID |
| Curso de admisión | `/api/v1/curso-admision` | GET lista, GET por ID, POST, PUT por ID, DELETE por ID |
| Edificio | `/api/v1/edificio` | GET lista, GET por ID, POST, PUT por ID, DELETE por ID |
| Examen diagnóstico | `/api/v1/examen-diagnostico` | GET lista, GET por ID, POST, PUT por ID, DELETE por ID |
| Expediente inicial | `/api/v1/exped-inicial` | GET lista, GET por ID, POST, PUT por ID, DELETE por ID |
| Grupo | `/api/v1/grupo` | GET lista, GET por ID, POST, PUT por ID, DELETE por ID |
| Guía de estudio | `/api/v1/guia-estudio` | GET lista, GET por ID, POST, PUT por ID, DELETE por ID |
| Horario de clase | `/api/v1/horario-clase` | GET lista, GET por ID, POST, PUT por ID, DELETE por ID |
| Inscripción | `/api/v1/inscripcion` | GET lista, GET por alumno y clase, POST, PUT por alumno y clase, DELETE por alumno y clase |
| Materias | `/api/v1/materias` | GET lista, GET por ID, POST, PUT por ID, DELETE por ID |
| Modalidades | `/api/v1/modalidades` | GET lista |
| Pago | `/api/v1/pago` | GET lista, GET por ID, POST, PUT por ID |
| Periodos escolares | `/api/v1/periodos` | GET lista, GET por ID, POST, PUT por ID, DELETE por ID |
| Persona | `/api/v1/persona` | GET lista, GET por ID, POST, PUT por ID, PUT para cambiar contraseña, DELETE por ID |
| Planes de estudio | `/api/v1/planes-estudio` | GET lista, GET por ID, POST, PUT por ID, DELETE por ID |
| Relación plan-materia | `/api/v1/plan-materia` | GET lista, GET por plan y materia, POST, PUT por plan y materia, DELETE por plan y materia |
| Rol | `/api/v1/rol` | GET lista, GET por ID, POST, PUT por ID, DELETE por ID |

### Ejemplo: crear una persona

Endpoint:

```http
POST http://localhost:8080/api/v1/persona
Content-Type: application/json
```

Ejemplo de cuerpo JSON:

```json
{
  "correo": "alumno@utl.edu.mx",
  "contrasenia": "Clave1234",
  "idRol": 4,
  "idAlumno": 1
}
```

Este ejemplo requiere que exista un alumno con ID `1` y que el rol `4` sea válido en la base de datos. Los identificadores son ilustrativos: utiliza IDs existentes en tu entorno.

Para cambiar la contraseña se utiliza `PUT /api/v1/persona/{id}/contrasenia`. Consulta el controlador y el servicio correspondientes para confirmar el formato exacto del cuerpo de esa petición.

**Importante:** algunas operaciones de eliminación realizan borrado lógico o pueden rechazarse cuando el registro está relacionado con otros datos. No asumas que todos los recursos se eliminan físicamente.

## Tecnologías

- Java 21
- Spring Boot 4.2.0
- Spring Web MVC
- Spring Data JDBC
- Spring Validation
- MySQL
- MySQL Connector/J
- Maven Wrapper

## Estructura del proyecto

```text
Sistema-UTL/
├── README.md
└── sistemaUTL/
    ├── pom.xml
    ├── mvnw
    ├── mvnw.cmd
    └── src/
        ├── main/
        │   ├── java/app.utl.sistemaUTL/
        │   │   ├── Controller/
        │   │   ├── DAO/
        │   │   ├── Model/
        │   │   ├── Service/
        │   │   ├── db/
        │   │   └── SistemaUtlApplication.java
        │   └── resources/
        │       └── application.properties
        └── test/
            └── java/app/utl/sistemaUTL/
```

- **Controller:** define las rutas HTTP de la API.
- **DAO:** realiza las operaciones de acceso a datos.
- **Model:** contiene las clases que representan las entidades.
- **Service:** contiene validaciones y lógica de negocio.
- **db:** contiene la conexión utilizada para acceder a MySQL.

## Autores



> -Jose Misael Claudio Roque
> 
>-Diego Oswaldo Serrano Angulo
> 
> -Paulo Jahaziel Alcaraz Ramirez

Grupo: LDSM41D — Programación Orientada a Objetos, 4.to cuatrimestre, UTL