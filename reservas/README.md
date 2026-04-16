# API REST - Gestión de Reservas de Hotel

Implementación en Spring Boot de la guía **Laboratorio_2.pdf**.

## Requisitos
- Java 21
- MySQL (XAMPP o local)

## Base de datos
Ejecuta el script:

- `hotel_reservas.sql`

Configuración por defecto (archivo `application.properties`):
- Base de datos: `hotel_reservas`
- Usuario: `root`
- Contraseña: vacía
- Puerto app: `8080`

## Ejecución
```bash
sh mvnw spring-boot:run
```

## Documentación Swagger (OpenAPI 3.0)

Una vez que la aplicación esté ejecutándose, accede a:

**Swagger UI:** http://localhost:8080/swagger-ui.html

**OpenAPI JSON:** http://localhost:8080/v3/api-docs

## Endpoints implementados

### Hoteles
- `GET /api/hoteles`
- `GET /api/hoteles/{id}`
- `POST /api/hoteles`
- `PUT /api/hoteles/{id}`

### Clientes
- `GET /api/clientes`
- `GET /api/clientes/{id}`
- `POST /api/clientes`
- `PUT /api/clientes/{id}`

### Reservas
- `GET /api/reservas`
- `GET /api/reservas/{id}`
- `POST /api/reservas`
- `PUT /api/reservas/{id}`

## Ejemplos de body JSON

### POST /api/hoteles
```json
{
  "nombre": "Hotel Paraíso",
  "direccion": "Calle 123",
  "estrellas": 4,
  "telefono": "555-1234"
}
```

### POST /api/clientes
```json
{
  "nombre": "Juan Pérez",
  "email": "juan@email.com",
  "telefono": "555-5678"
}
```

### POST /api/reservas
```json
{
  "fecha_entrada": "2025-05-01",
  "fecha_salida": "2025-05-07",
  "num_huespedes": 2,
  "hotel_id": 1,
  "cliente_id": 1
}
```

## Códigos HTTP
- `200 OK` para GET/PUT exitoso
- `201 Created` para POST exitoso
- `400 Bad Request` para body inválido
- `404 Not Found` para recurso no existente
- `500 Internal Server Error` para errores inesperados

## Arquitectura

### Paquetes
- **controller**: Endpoints REST con anotaciones Swagger
- **service**: Lógica de negocio
- **model**: Entidades JPA
- **repository**: Acceso a datos
- **dto**: Objetos de transferencia de datos
- **config**: Configuración de OpenAPI
