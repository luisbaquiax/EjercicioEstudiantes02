# Inscripción de estudiantes y cursos

API con Java 21, Spring Boot, PostgreSQL y migraciones Flyway. Se requiere Docker con Compose.

## Inicio

1. Copia `.env.example` a `.env` y cambia la contraseña. El archivo `.env` es privado y no debe subirse a Git.
2. Ejecuta `docker compose up --build -d`.
3. Swagger está disponible en http://localhost:8080/swagger-ui.html.

PostgreSQL guarda los datos en el volumen `postgres_data`. `docker compose down` detiene los servicios sin borrar ese volumen. Eliminar el volumen borra los datos.

Flyway crea el esquema automáticamente al iniciar; Hibernate valida que las entidades coincidan con él. La asignación guarda la fecha en la zona America/Guatemala y descuenta un lugar dentro de la misma transacción.

## Ejemplos

```sh
curl -X POST http://localhost:8080/api/students -H 'Content-Type: application/json' -d '{"carne":"2026001","nombre":"Ana","correo":"ana@example.com"}'
curl -X POST http://localhost:8080/api/courses -H 'Content-Type: application/json' -d '{"codigo":"MAT1","nombre":"Matemática","cupo":30}'
curl http://localhost:8080/api/courses
curl -X POST http://localhost:8080/api/students/1/courses -H 'Content-Type: application/json' -d '{"courseId":1}'
curl http://localhost:8080/api/students/1/courses
curl 'http://localhost:8080/api/courses/MAT1/students?from=2026-01-01&to=2026-12-31'
```

El intervalo de fechas es inclusivo y debe indicarse en formato ISO `AAAA-MM-DD`. Un curso inexistente responde 404; sin coincidencias se devuelve `[]`.

| Estado | Código | Significado |
| --- | --- | --- |
| 400 | VALIDATION_ERROR | Entrada inválida |
| 404 | RESOURCE_NOT_FOUND | Recurso o ruta inexistente |
| 405 | METHOD_NOT_ALLOWED | Método no permitido |
| 409 | DUPLICATE_RESOURCE | Carné, correo o código repetido |
| 409 | COURSE_ALREADY_ASSIGNED | Curso ya asignado |
| 409 | COURSE_FULL | Curso sin cupo |
| 500 | INTERNAL_ERROR | Error interno |

Arquitectura: adaptador web → puerto de entrada → servicio de aplicación → puerto de salida → adaptador JPA → PostgreSQL. Cada feature separa sus puertos en `application/port/in` y `application/port/out`, y sus adaptadores en `infrastructure/adapter/in` y `infrastructure/adapter/out`.

Las pruebas automatizadas adicionales están pendientes.
