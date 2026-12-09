# Guía de Instalación y Puesta en Marcha — Sistema UTL

Este documento detalla los pasos necesarios para configurar el entorno, desplegar la base de datos y ejecutar localmente la API REST del **Sistema Integral de Gestión Escolar de la Universidad Tecnológica de León (UTL)**.

---

## 1. Requisitos del Sistema

Antes de comenzar, asegúrate de contar con las siguientes herramientas instaladas en tu equipo:

* **Java Development Kit (JDK):** Versión **21**.
* **Gestor de Base de Datos:** **MySQL Server 8.0** o superior, junto con **MySQL Workbench**.
* **Puerto de Red:** El puerto `3306` debe estar disponible para MySQL y el puerto `8080` libre para el servidor de Spring Boot.
* **Apache Maven:** Opcional (el proyecto incluye **Maven Wrapper** `mvnw` / `mvnw.cmd` para descargar dependencias automáticamente).
* **Cliente HTTP:** **Postman**, Insomnia o un Frontend Web para consumir y probar los endpoints.
* ** IntelliJ IDEA 2024.1.7 o superior**  esto para poder ejecutar el proyecto de manera correcta.
---

## 2. Clonación del Repositorio

1. Abre una terminal (CMD, PowerShell, Bash o Zsh) y clona el repositorio del proyecto esto puede ser incluso dentro de :

   ```bash
   git clone <URL-DEL-REPOSITORIO>
   ```
**NOTA** dentro de el programa intelli J IDEA en la pantalla de inicio puedes precionar en el boton **Get from VCS** y colocando el Repository url de gitHub.

2.Accede al directorio raíz del proyecto Spring Boot:

   ```bash
   cd Sistema-UTL/sistemaUTL
   ```

---

## 3. Configuración de la Base de Datos (MySQL)

1. Abre **MySQL Workbench** y conéctate a tu instancia local de MySQL (`localhost:3306`).
2. Crea el esquema llamado `UTL` (o `utl`) e importa el script SQL oficial del proyecto.
   > **Nota:** Asegúrate de que el script ejecutado contenga todas las tablas, relaciones y procedimientos almacenados (`sp_*`) requeridos por la API.
3. **Dato importante sobre usuarios iniciales:** Las entidades base de personas (`aspirante`, `alumno`, `profesor` y `administrativo`) no tienen endpoints `POST` propios en esta versión. Si deseas crear cuentas de acceso (`/api/v1/persona`), primero deberás insertar un registro manualmente en su tabla correspondiente en MySQL Workbench y obtener su ID generado mediante `LAST_INSERT_ID()`.

---

## 4. Configuración de la Aplicación (`application.properties`)

1. Navega a la ruta `src/main/resources/application.properties` dentro de la carpeta `sistemaUTL`.
2. Configura las credenciales de conexión a tu base de datos local y verifica que la propiedad de deserialización JSON esté activa:  NOTA: Esto lo puedes hacer desde IntelliJ IDEA.

   ```properties
   # Configuración de conexión a MySQL
   db.url=jdbc:mysql://localhost:3306/UTL?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Mexico_City
   db.user=root
   db.password=TU_CONTRASEÑA_AQUI

   # Propiedad obligatoria para evitar errores al omitir IDs autoincrementales en peticiones POST
   spring.jackson.deserialization.fail-on-null-for-primitives=false
   ```

   > **Advertencia de seguridad:** Nunca subas contraseñas reales de producción o personales al repositorio público.

---

## 5. Ejecución del Proyecto

Desde la terminal, ubicado dentro de la carpeta `Sistema-UTL/sistemaUTL`, ejecuta el comando correspondiente a tu sistema operativo para compilar y levantar el servidor con **Spring Boot 4.2.0**:

* **En Windows (CMD / PowerShell):**
  ```bat
  mvnw.cmd spring-boot:run
  ```

* **En Linux o macOS:**
  ```bash
  ./mvnw spring-boot:run
  ```

*(La primera ejecución tomará unos minutos mientras Maven descarga todas las dependencias necesarias: Spring Web MVC, Spring Data JDBC, Spring Validation y MySQL Connector/J).*

---

## 6. Verificación de la Instalación

Una vez que la consola indique que la aplicación `SistemaUtlApplication` ha iniciado correctamente:

1. Abre **Postman** o tu navegador web.
2. Realiza una petición `GET` de prueba a alguno de los catálogos base (por ejemplo, Campus o Roles):

   ```http
   GET http://localhost:8080/api/v1/campus
   ```

3. Si el servidor responde con un código **`200 OK`** y devuelve el listado en formato JSON, la instalación fue exitosa.
4. Para peticiones `POST` o `PUT`, recuerda incluir siempre el encabezado `Content-Type: application/json`.

---

## 7. Solución de Problemas Comunes

| Problema / Error | Causa Probable | Solución |
| :--- | :--- | :--- |
| **Error `500 Internal Server Error` al iniciar o consultar** | Credenciales incorrectas en `application.properties`, servicio de MySQL detenido o esquema `UTL` no importado. | Verifica que MySQL esté corriendo en el puerto `3306` y que `db.user` y `db.password` coincidan con tu servidor. |
| **Error `"El cuerpo de la petición no es un JSON válido"`** | Falta la propiedad de Jackson o el JSON enviado en Postman tiene comas sobrantes. | Verifica que `spring.jackson.deserialization.fail-on-null-for-primitives=false` esté en `application.properties` y selecciona `Body -> raw -> JSON` en Postman. |
| **Error `"El aspirante / alumno / profesor seleccionado no existe"`** | Intentas crear un usuario en `/api/v1/persona` con un ID que aún no existe en MySQL. | Ejecuta primero el `INSERT` correspondiente en la tabla base (`alumno`, `profesor`, etc.) dentro de MySQL Workbench. |
| **Puerto `8080` en uso** | Otra aplicación está ocupando el puerto por defecto de Tomcat. | Detén el proceso que usa el puerto `8080` o agrega `server.port=8081` en `application.properties`. |