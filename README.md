# BTG Funds Platform

Prueba técnica resuelta con:
- Java 17
- Spring Boot 3
- PostgreSQL
- JWT + BCrypt
- Terraform para AWS
- Node.js para utilidades de Postman

## Funcionalidades
- Registro y login.
- Suscripción a fondos.
- Cancelación de suscripción.
- Historial de transacciones.
- Notificación por canal preferido.
- Endpoint admin para demostrar autorización por rol.

## Arquitectura
Ver [docs/architecture.md](docs/architecture.md).

## Ejecución local
1. Levantar PostgreSQL con la base `btg`.
2. Configurar variables de entorno:
   - `DB_URL`
   - `DB_USERNAME`
   - `DB_PASSWORD`
   - `JWT_SECRET`
3. Ejecutar:

```bash
mvn spring-boot:run
```

## Endpoints
- `POST /api/auth/register`
- `POST /api/auth/login`
- `GET /api/funds`
- `POST /api/funds/subscribe`
- `POST /api/funds/cancel`
- `GET /api/transactions`
- `GET /api/admin/transactions`

## SQL
Los scripts solicitados están en `sql/btg`.

## Infraestructura
La infraestructura AWS con Terraform está en `infra/terraform`.

## Postman
La colección está en `postman/btg-funds.postman_collection.json`.

## Nota sobre la URL del repositorio
Este entorno no publica repositorios por sí solo. El código quedó listo para que se haga `git push` y se comparta la URL final al cliente.
