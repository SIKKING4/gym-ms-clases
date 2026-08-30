# gym-ms-clases

Microservicio de gestión de clases del gimnasio.

## Stack

- Java 17
- Spring Boot 3.3.2 (`spring-boot-starter-web`, `spring-boot-starter-data-jpa`)
- Base de datos H2 embebida en memoria (`jdbc:h2:mem:clasesdb`)
- Lombok
- `RestTemplate` para consumir `gym-ms-entrenadores`

## Ejecución

```bash
./mvnw spring-boot:run
```

El servicio arranca en el puerto `8082`.

## Endpoints

| Método | Ruta | Descripción |
|--------|------|-------------|
| `POST` | `/api/gimnasio/clases` | Programa una clase |
| `GET`  | `/api/gimnasio/clases` | Lista todas las clases |

### Ejemplo

```bash
curl -X POST http://localhost:8082/api/gimnasio/clases \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Yoga Matutino","horario":"2026-09-01T08:00:00","capacidadMaxima":20,"entrenadorId":1}'

curl http://localhost:8082/api/gimnasio/clases
```

## Modelo

`Clase`: `id`, `nombre`, `horario`, `capacidadMaxima`, `entrenadorId`

La clase solo guarda el identificador del entrenador (`entrenadorId`), no el objeto completo.

## Comunicación con gym-ms-entrenadores

Al programar una clase, el servicio consulta `GET /api/gimnasio/entrenadores/{id}` en
`gym-ms-entrenadores` mediante `RestTemplate` para resolver los datos del entrenador y
registrarlos en el log. Es la única comunicación entre microservicios del sistema.

La URL base del servicio de entrenadores es configurable:

| Propiedad | Variable de entorno | Valor por defecto |
|-----------|---------------------|-------------------|
| `entrenadores.base-url` | `ENTRENADORES_BASE_URL` | `http://localhost:8083` |

## Datos de ejemplo

Al arrancar se cargan 2 clases de ejemplo (`DataLoader`) con `entrenadorId` 1 y 2.

## Consola H2

Disponible en `http://localhost:8082/h2-console` (JDBC URL `jdbc:h2:mem:clasesdb`, usuario `sa`, sin contraseña).
