# TaskHub API

> Backend en Spring Boot para equipos pequeños que necesitan gestionar proyectos, tareas y colaboración con seguridad JWT.

TaskHub API es un proyecto backend compacto pero completo, pensado para mostrar el tipo de trabajo esperado de un **Backend Java Engineer** sólido: diseño REST limpio, modelado con JPA/Hibernate, Spring Security, validación, manejo de errores y una base orientada a producción sin complejidad innecesaria.

## Por qué destaca este proyecto

- Flujo real de autenticación con JWT.
- Modelo de dominio con usuarios, proyectos, tareas y comentarios.
- Control de acceso por roles con `ADMIN`, `MANAGER` y `USER`.
- API REST con validación, códigos de estado y manejo centralizado de errores.
- Configuración con PostgreSQL + Flyway para trabajar con una base de datos real.
- Swagger/OpenAPI para explorar la API con facilidad.
- Estructura preparada para pruebas con Spring Boot Test.

## Stack tecnológico

- Java 21
- Spring Boot 3.3
- Spring Web
- Spring Data JPA / Hibernate
- Spring Security
- JWT authentication
- PostgreSQL + Flyway
- Bean Validation
- Swagger / OpenAPI
- Actuator
- JUnit 5 + Spring Boot Test

## Funcionalidades principales

- Registrar e iniciar sesión de usuarios.
- Emitir tokens JWT para endpoints protegidos.
- Crear y gestionar proyectos.
- Crear tareas dentro de proyectos.
- Asignar tareas a usuarios.
- Actualizar estado y prioridad de las tareas.
- Añadir comentarios a las tareas.
- Filtrar y listar datos del dominio por propiedad del recurso.

## Resumen de la API

### Autenticación

- `POST /api/auth/register`
- `POST /api/auth/login`

### Proyectos

- `POST /api/projects`
- `GET /api/projects`
- `GET /api/projects/{projectId}`

### Tareas y comentarios

- `POST /api/projects/{projectId}/tasks`
- `GET /api/projects/{projectId}/tasks`
- `PATCH /api/tasks/{taskId}/status`
- `POST /api/tasks/{taskId}/comments`
- `GET /api/tasks/{taskId}/comments`

## Modelo de dominio

- `AppUser` con roles y autenticación basada en JWT.
- `Project` propiedad de un usuario.
- `Task` vinculada a un proyecto y opcionalmente asignada a un usuario.
- `Comment` asociado a una tarea y escrito por un usuario.
- Campos compartidos de auditoría para fechas de creación y actualización.

## Ejecución local

### Requisitos

- Java 21
- Maven 3.9+
- PostgreSQL 16+ or Docker

### Levantar la base de datos con Docker

```bash
docker compose up -d
```

### Ejecutar la aplicación

```bash
mvn spring-boot:run
```

### Variables de entorno útiles

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`
- `JWT_SECRET`
- `JWT_EXPIRATION_MINUTES`
- `JWT_ISSUER`

## Documentación de la API

Cuando la aplicación esté en marcha, Swagger UI estará disponible en:

```text
/swagger-ui.html
```

## Estructura del proyecto

- `domain` para entidades y enums.
- `repository` para los repositorios Spring Data JPA.
- `service` para la lógica de negocio.
- `security` para JWT y autenticación.
- `web` para controladores, DTOs y manejo global de errores.
