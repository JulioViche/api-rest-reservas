# API REST para Gestión de Reservas de Hotel

## 1. Objetivo
Desarrollar una API REST funcional que permita gestionar la información de Hoteles, Clientes y Reservas utilizando Node.js (Express) o Python (Flask/FastAPI) y una base de datos MySQL.

Esta práctica se centrará únicamente en la implementación de las operaciones CRUD básicas (GET, POST, PUT). No es necesario implementar autenticación, validación de permisos ni medidas de seguridad avanzadas en esta fase.

## 2. Descripción del escenario de negocio
Una pequeña cadena hotelera necesita un sistema básico para registrar sus hoteles, dar de alta a sus clientes y gestionar las reservas realizadas. Se requiere una API que permita:
- Consultar la lista de hoteles, clientes y reservas.
- Registrar nuevos hoteles, clientes y reservas.
- Modificar los datos de un hotel, cliente o reserva existente.

## 3. Modelo de Datos y Relaciones
La base de datos se llamará `hotel_reservas` y contendrá las siguientes tablas con una relación de uno a varios:

### Tabla: hoteles
| Campo     | Tipo         | Restricciones                |
|-----------|--------------|-----------------------------|
| id        | INT          | PRIMARY KEY, AUTO_INCREMENT  |
| nombre    | VARCHAR(100) | NOT NULL                    |
| direccion | VARCHAR(255) | NOT NULL                    |
| estrellas | INT          |                             |
| telefono  | VARCHAR(20)  |                             |

### Tabla: clientes
| Campo   | Tipo         | Restricciones                |
|---------|--------------|-----------------------------|
| id      | INT          | PRIMARY KEY, AUTO_INCREMENT  |
| nombre  | VARCHAR(100) | NOT NULL                    |
| email   | VARCHAR(100) | UNIQUE, NOT NULL            |
| telefono| VARCHAR(20)  |                             |

### Tabla: reservas
| Campo         | Tipo         | Restricciones                        |
|---------------|--------------|-------------------------------------|
| id            | INT          | PRIMARY KEY, AUTO_INCREMENT         |
| fecha_entrada | DATE         | NOT NULL                            |
| fecha_salida  | DATE         | NOT NULL                            |
| num_huespedes | INT          | DEFAULT 1                           |
| hotel_id      | INT          | FOREIGN KEY (hoteles.id), NOT NULL  |
| cliente_id    | INT          | FOREIGN KEY (clientes.id), NOT NULL |

#### Relaciones:
- Un Hotel puede tener muchas Reservas.
- Un Cliente puede tener muchas Reservas.
- Una Reserva pertenece a un único Hotel y a un único Cliente.

## 4. Especificación de la API REST
La API debe responder en formato JSON y utilizar los siguientes endpoints y códigos de estado HTTP.

### 4.1. Endpoints para Hoteles (`/api/hoteles`)
| Método | Endpoint           | Descripción                              | Body (JSON) de ejemplo |
|--------|--------------------|------------------------------------------|-----------------------|
| GET    | /api/hoteles       | Obtener listado de todos los hoteles.    | -                     |
| GET    | /api/hoteles/{id}  | Obtener un hotel específico por ID.      | -                     |
| POST   | /api/hoteles       | Crear un nuevo hotel.                    | { "nombre": "Hotel Paraíso", "direccion": "Calle 123", "estrellas": 4, "telefono": "555-1234" } |
| PUT    | /api/hoteles/{id}  | Actualizar todos los datos de un hotel.  | { "nombre": "Hotel Paraíso Editado", "direccion": "Avenida Siempre Viva", "estrellas": 5, "telefono": "555-9999" } |

### 4.2. Endpoints para Clientes (`/api/clientes`)
| Método | Endpoint             | Descripción                              | Body (JSON) de ejemplo |
|--------|----------------------|------------------------------------------|-----------------------|
| GET    | /api/clientes        | Obtener listado de todos los clientes.   | -                     |
| GET    | /api/clientes/{id}   | Obtener un cliente específico por ID.    | -                     |
| POST   | /api/clientes        | Crear un nuevo cliente.                  | { "nombre": "Juan Pérez", "email": "juan@email.com", "telefono": "555-5678" } |
| PUT    | /api/clientes/{id}   | Actualizar todos los datos de un cliente.| { "nombre": "Juan Pérez Actualizado", "email": "juan_nuevo@email.com", "telefono": "555-0000" } |

### 4.3. Endpoints para Reservas (`/api/reservas`)
| Método | Endpoint             | Descripción                              | Body (JSON) de ejemplo |
|--------|----------------------|------------------------------------------|-----------------------|
| GET    | /api/reservas        | Obtener listado de todas las reservas.   | -                     |
| GET    | /api/reservas/{id}   | Obtener una reserva específica por ID.   | -                     |
| POST   | /api/reservas        | Crear una nueva reserva.                 | { "fecha_entrada": "2025-05-01", "fecha_salida": "2025-05-07", "num_huespedes": 2, "hotel_id": 1, "cliente_id": 1 } |
| PUT    | /api/reservas/{id}   | Actualizar todos los datos de una reserva.| { "fecha_entrada": "2025-06-01", "fecha_salida": "2025-06-07", "num_huespedes": 3, "hotel_id": 2, "cliente_id": 2 } |

### 4.4. Códigos de estado HTTP esperados (mínimos)
- 200 OK: Petición GET o PUT exitosa.
- 201 Created: Petición POST exitosa (recurso creado).
- 400 Bad Request: Datos enviados en el body son inválidos.
- 404 Not Found: El recurso solicitado no existe.
- 500 Internal Server Error: Error inesperado en el servidor.

## 5. Requisitos técnicos y de entrega
1. Base de datos: Utilizar MySQL. Se debe proporcionar un script `.sql` con la creación de la base de datos y las tablas.
2. Conexión: La aplicación debe conectarse a MySQL utilizando las credenciales root/"" (sin contraseña) o las especificadas en un archivo de configuración `.env` (opcional).
3. Lenguaje: Elegir entre Node.js (Express) o Python (Flask/FastAPI).
4. Estructura de la respuesta JSON para errores (opcional): `{ "error": "Mensaje descriptivo del error" }`.
5. Entregables:
   - Código fuente de la API (repositorio o archivo comprimido).
   - Archivo `hotel_reservas.sql` para crear la base de datos.
   - Breve archivo `README.md` indicando cómo ejecutar el proyecto (instalar dependencias, configurar BD, puerto de escucha).
