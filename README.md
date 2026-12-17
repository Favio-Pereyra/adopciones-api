
# API Adopciones

API REST desarrollada con **Java 21**, **Spring Boot 4.1.2** y **Maven** para gestionar mascotas, tipos de mascotas, usuarios y adopciones.

## Tecnologías utilizadas

- Java 21
- Spring Boot 4.1.2
- Spring Web MVC
- Spring Data JPA
- H2 Database
- Spring Security
- HTTP Basic Authentication
- Springdoc OpenAPI / Swagger UI
- Spring Boot Actuator
- Maven

## Requisitos previos

- JDK 21.
- Maven 3.10 o compatible.
- IntelliJ IDEA u otro IDE compatible (opcional).

## Configuración

La aplicación utiliza el puerto **8081**.

La configuración principal se encuentra en `src/main/resources/application.properties`.

### Base de datos H2

La aplicación utiliza una base H2 en memoria:

- URL JDBC: `jdbc:h2:mem:adopciones`
- Usuario: `sa`
- Contraseña: vacía
- Consola: http://localhost:8081/h2-console

**Importante:** al utilizar una base en memoria, los datos se pierden cuando se detiene la aplicación.

### Seguridad - Basic Authentication

La API utiliza **Spring Security con autenticación HTTP Basic** para proteger los endpoints que requieren autorización.

Las credenciales se configuran mediante las siguientes propiedades:

- `app.security.basic.username`
- `app.security.basic.password`

También pueden sobrescribirse mediante las siguientes variables de entorno:

- `API_BASIC_USERNAME`
- `API_BASIC_PASSWORD`

Los valores predeterminados de desarrollo y evaluación son:

- Usuario: `apAdmin`
- Contraseña: `apAdmin2`

Estas credenciales son únicamente para desarrollo y evaluación académica. Deben cambiarse antes de desplegar la aplicación en un entorno real.

No publicar credenciales reales en el repositorio.

## Cómo ejecutar el proyecto

### Desde IntelliJ IDEA

1. Abrir el proyecto Maven.
2. Verificar que el Project SDK esté configurado con Java 21.
3. Recargar los proyectos Maven.
4. Ejecutar la clase principal:

`com.apiadopcion.adopciones_api.AdopcionesApiApplication`

### Desde una terminal con Maven instalado

En la carpeta donde se encuentra `pom.xml`, ejecutar:

```bash
mvn clean verify
mvn spring-boot:run
```

Para generar el JAR:

```bash
mvn clean package
```

El artefacto generado se encuentra en:

`target/adopciones-api-0.0.1-SNAPSHOT.jar`

Para ejecutarlo:

```bash
java -jar target/adopciones-api-0.0.1-SNAPSHOT.jar
```

## Documentación Swagger / OpenAPI

Con la aplicación iniciada, abrir:

http://localhost:8081/swagger-ui/index.html

La documentación permite consultar las operaciones disponibles y ejecutar los endpoints.

Para las operaciones protegidas con Basic Auth:

1. Seleccionar **Authorize** en Swagger.
2. Ingresar el usuario y la contraseña de desarrollo.
3. Confirmar la autorización y ejecutar la operación.

Los endpoints configurados como públicos pueden consultarse sin credenciales. Los endpoints protegidos requieren autenticación.

## Endpoints disponibles

| Método | Endpoint | Acceso | Descripción |
|---|---|---|---|
| GET | `/api/mascotas` | Público | Consultar mascotas disponibles |
| POST | `/api/mascotas` | Autenticado | Registrar una mascota |
| PUT | `/api/mascotas/{id}` | Autenticado | Actualizar una mascota |
| DELETE | `/api/mascotas/{id}` | Autenticado | Eliminar una mascota |
| GET | `/api/tipos-mascota` | Público | Listar tipos de mascotas |
| POST | `/api/tipos-mascota` | Autenticado | Crear un tipo de mascota |
| POST | `/api/usuarios` | Público | Registrar un usuario |
| POST | `/api/adopciones` | Autenticado | Registrar una adopción |

Los recursos protegidos utilizan autenticación HTTP Basic mediante Spring Security.

## Ejemplos de peticiones JSON

### Crear tipo de mascota

`POST /api/tipos-mascota`

```json
{
  "nombre": "Perro"
}
```

### Registrar usuario

`POST /api/usuarios`

```json
{
  "nombre": "Ana Pérez",
  "correo": "ana@example.com",
  "telefono": "2645551234"
}
```

### Registrar mascota

`POST /api/mascotas`

```json
{
  "nombre": "Toby",
  "tipoMascotaId": 1,
  "edad": 3,
  "disponible": true
}
```

El `tipoMascotaId` debe corresponder a un tipo de mascota existente.

### Registrar adopción

`POST /api/adopciones`

```json
{
  "mascotaId": 1,
  "usuarioId": 1,
  "fechaAdopcion": "2026-11-27"
}
```

La mascota y el usuario deben existir. La mascota debe estar disponible para poder ser adoptada.

## Monitoreo con Spring Boot Actuator

La aplicación expone los siguientes endpoints de monitoreo:

| Endpoint | Descripción |
|---|---|
| `http://localhost:8081/actuator/health` | Estado de salud de la aplicación |
| `http://localhost:8081/actuator/info` | Información general de la API |
| `http://localhost:8081/actuator/metrics` | Métricas disponibles |

En la configuración actual, estos endpoints están permitidos sin autenticación para facilitar la evaluación local. En un entorno productivo se recomienda restringir el acceso, especialmente a `metrics`, y evitar exponer detalles internos de salud.

## Pruebas

Las pruebas se encuentran en:

`src/test/java/com/apiadopcion/adopciones_api/`

Cobertura actual:

- `MascotaControllerTest`: 4 pruebas.
- `TipoMascotaControllerTest`: 2 pruebas.
- `AdopcionControllerTest`: 1 prueba.
- `UsuarioControllerTest`: 1 prueba.
- `AdopcionesApiApplicationTests`: 1 prueba de carga del contexto.

**Total: 9 pruebas ejecutadas correctamente.**

Resultado de la última ejecución:

- Tests run: 9.
- Failures: 0.
- Errors: 0.
- Skipped: 0.
- Build: SUCCESS.

Para ejecutar las pruebas:

```bash
mvn clean verify
```

## Manejo de errores

La API utiliza respuestas de error basadas en `ProblemDetail` para comunicar errores de autenticación, autorización y excepciones de la aplicación.

## Estructura general

```text
src/
├── main/
│   ├── java/com/apiadopcion/adopciones_api/
│   │   ├── config/
│   │   ├── controller/
│   │   ├── dto/
│   │   ├── entity/
│   │   ├── exception/
│   │   ├── repository/
│   │   └── service/
│   └── resources/
│       └── application.properties
└── test/
    └── java/com/apiadopcion/adopciones_api/
        └── controller/
```

## Credenciales de evaluación

Para probar los endpoints protegidos:

- Usuario: `apAdmin`
- Contraseña: `apAdmin2`

Los endpoints públicos no requieren autenticación.

Estas credenciales son valores predeterminados de desarrollo y evaluación académica. No deben utilizarse en producción.

## Consideraciones para la entrega

- No publicar credenciales reales.
- La autenticación implementada utiliza HTTP Basic Authentication.
- La base H2 configurada es temporal y en memoria.
- Swagger y los endpoints de Actuator están habilitados para facilitar la revisión del proyecto.
- Para un entorno productivo se recomienda utilizar una base de datos persistente, gestionar secretos de forma segura y restringir los endpoints de monitoreo.
