# Micro-Monitoreo - Microservicio de Monitoreo

Microservicio Spring Boot para el monitoreo en tiempo real de incendios activos. Gestiona el ciclo de vida de incendios y estadísticas.

## Tecnologías

- Spring Boot 3.3.4, Spring Data JPA, Spring Validation, Spring Cloud
- PostgreSQL (AWS RDS), H2 (tests)
- Apache Kafka
- JaCoCo, Mockito, JUnit 5, Springdoc OpenAPI

## Endpoints

| Método | Ruta | Descripción |
|--------|------|-------------|
| GET | `/api/monitoreo/active` | Incendios activos |
| GET | `/api/monitoreo/fires/{id}` | Obtener incendio por ID |
| GET | `/api/monitoreo/stats` | Estadísticas |
| DELETE | `/api/monitoreo/fires/{id}` | Eliminar incendio |

Swagger: `http://localhost:8082/swagger-ui/index.html`

## Ejecutar

```bash
.\mvnw.cmd spring-boot:run
```

## Pruebas

```bash
.\mvnw.cmd test        # ejecutar tests
.\mvnw.cmd verify      # tests + JaCoCo report
```

Cobertura: **100%**

## Capturas

<img width="953" height="150" alt="image" src="https://github.com/user-attachments/assets/95607fa5-4ffe-47da-a101-08107ce1af83" />

