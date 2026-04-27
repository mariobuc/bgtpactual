# Arquitectura

## Decisión
Se eligió una arquitectura de capas con Spring Boot porque la prueba privilegia rapidez de entrega, mantenibilidad y claridad del dominio. El sistema se separa en:
- `web` para controladores y DTOs.
- `service` para reglas de negocio.
- `domain` para entidades y enums.
- `repository` para persistencia.
- `security` para JWT y autenticación.

## Diagrama

```mermaid
flowchart LR
    C[Client / Postman] --> A[Spring Boot API]
    A --> S[Security JWT + BCrypt]
    A --> B[Business Services]
    B --> R[(PostgreSQL)]
    B --> N[Notification Service]
    N --> E[Email or SMS channel]
```

## Seguridad
- Autenticación con JWT.
- Contraseñas con BCrypt.
- Autorización por rol con `USER` y `ADMIN`.
- Endpoints públicos limitados a login/registro y documentación.
- Validación de entrada con Bean Validation.
- Manejo centralizado de errores.

## AWS
La propuesta de despliegue usa Terraform para provisionar:
- API en contenedor.
- Base PostgreSQL administrada.
- Red y seguridad por grupos de seguridad.
- Repositorio de imágenes en ECR.
- Servicio administrado para ejecución del contenedor.

## Observaciones
La notificación queda desacoplada por interfaz. En una versión productiva se conectaría a SES para email y SNS para SMS, conservando la misma capa de servicio.
