# Backend — Banca (Spring Boot 3.2.x · Web + Data JPA + H2 + Swagger UI)

API REST que permite **consultar una cuenta** y **registrar un movimiento**
(depósito o retiro). Java 17, arquitectura en capas, H2 en memoria y Lombok
(para reducir boilerplate de getters/constructores).

## Ejecutar
```powershell
mvn spring-boot:run
```
o empaquetar y correr el jar:
```powershell
mvn clean package
java -jar target/backend-0.0.1-SNAPSHOT.jar
```

## Datos iniciales (semilla)
Al arrancar, [`config/DataInitializer`](src/main/java/com/example/demo/config/DataInitializer.java)
crea dos cuentas en H2 (base **en memoria**: se reinicia en cada arranque):

| id | accountNumber  | balance |
|----|----------------|---------|
| 1  | 0001-2345-6789 | 1000.00 |
| 2  | 0002-9876-5432 |  250.50 |

Pruébalo con `GET /api/accounts/1`.

## Documentación de la API (Swagger)
- Swagger UI:  `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`

Ese contrato OpenAPI es el que consume el frontend para **generar su cliente**.

## Pruebas
```powershell
mvn test
```
- `TransactionServiceTest` — reglas de saldo: depósito, retiro y fondos insuficientes.
- `DemoApplicationTests` — carga del contexto completo.

> Las pruebas están fuera del alcance del reto; se deja un set mínimo que
> documenta la regla central y mantiene verde el build.

## Endpoints

| Método | Ruta                  | Cuerpo                        | Respuesta                                |
|--------|-----------------------|-------------------------------|------------------------------------------|
| GET    | `/api/accounts/{id}`  | —                             | `200` cuenta · `400` · `404`             |
| POST   | `/api/transactions`   | `{ accountId, type, amount }` | `201` movimiento · `400` · `404` · `422` |

`type` ∈ `{ DEPOSIT, WITHDRAWAL }`. `amount` > 0 con máximo 2 decimales. Un
retiro mayor al saldo devuelve `422`.

## Estructura
```
com.example.demo
├── DemoApplication.java
├── account/      Account (entidad rica: deposit/withdraw), AccountRepository,
│                 AccountService (@Service concreto), AccountController,
│                 dto/AccountResponse, AccountNotFoundException, InsufficientFundsException
├── transaction/  Transaction, TransactionType, TransactionRepository,
│                 TransactionService (@Service concreto), TransactionController,
│                 dto/(TransactionRequest, TransactionResponse)
├── common/       ApiError, GlobalExceptionHandler
└── config/       DataInitializer (semilla), WebCorsConfig
```

## Diagramas
Modelo de datos y diagramas de secuencia (con las reglas de negocio) en
[docs/diagrams.md](docs/diagrams.md)

## Logs
SLF4J para diagnóstico (poder revisar por qué falla algo). **No se registran
datos sensibles** (montos, saldos ni números de cuenta): solo el tipo de
operación + id de cuenta, y el stack trace completo únicamente para errores
inesperados (500). Nivel en `logging.level.com.example.demo`.

## Configuración
- Puerto, H2 y CORS en `src/main/resources/application.properties`.
- Orígenes CORS: propiedad `app.cors.allowed-origins` (por defecto `http://localhost:4200`).
- Consola H2: `http://localhost:8080/h2-console` (JDBC `jdbc:h2:mem:appdb`, user `sa`).
