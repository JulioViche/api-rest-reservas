# API REST para Gestión de Reservas de Hotel

Este proyecto es una API REST desarrollada con Spring Boot para gestionar la información de hoteles, clientes y reservas, como parte de una práctica de desarrollo de backend.

## 🚀 Tecnologías Utilizadas

*   **Java 21**
*   **Spring Boot 4**
*   **Spring Data JPA** (Hibernate)
*   **Maven** como gestor de dependencias
*   **MySQL** como base de datos

---

## 📋 Prerrequisitos

Antes de empezar, asegúrate de tener instalado:

*   **JDK 21** o superior.
*   **Apache Maven**.
*   **MySQL**, que puede ser instalado a través de XAMPP, WAMP o de forma independiente.
*   Opcionalmente un cliente de API como [Postman](https://www.postman.com/) o la extensión [Thunder Client](https://marketplace.visualstudio.com/items?itemName=rangav.vscode-thunder-client) para VS Code.

---

## ⚙️ Configuración

### 1. Base de Datos

La aplicación está configurada para conectarse a una base de datos MySQL.

*   **Nombre de la BD:** `hotel_reservas`
*   **Usuario:** `root`
*   **Contraseña:** (vacía)

La aplicación creará la base de datos y las tablas automáticamente al arrancar gracias a la siguiente configuración en `reservas/src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hotel_reservas?createDatabaseIfNotExist=true
spring.jpa.hibernate.ddl-auto=update
```

Alternativamente, puedes crear la base de datos y las tablas manualmente ejecutando el script proporcionado en `docs/hotel_reservas.sql`.

### 2. Clonar el Repositorio

```bash
git clone <url-del-repositorio>
cd api-rest-reservas
```

---

## ▶️ Cómo Ejecutar el Proyecto

### Desde Visual Studio Code (Recomendado)

1.  Asegúrate de tener el **"Extension Pack for Java"** de Microsoft instalado.
2.  Inicia el servidor MySQL (usando XAMPP o el servicio correspondiente).
3.  Abre el archivo `reservas/src/main/java/com/apirest/reservas/ReservasApplication.java`.
4.  Haz clic en el botón **"Run"** que aparece sobre el método `main`.

### Desde la Terminal

1.  Asegúrate de que tu terminal esté en la carpeta `reservas/` (la que contiene el `pom.xml`).
2.  Inicia el servidor MySQL.
3.  Ejecuta el siguiente comando Maven:

    ```bash
    mvn spring-boot:run
    ```

La API estará disponible en `http://localhost:8080`.

---

## Endpoints Disponibles

Actualmente, solo los endpoints para la gestión de **Clientes** están implementados.

### Clientes (`/api/clientes`)

*   **`GET /api/clientes`**
    *   **Descripción:** Obtiene un listado de todos los clientes.
    *   **Respuesta Exitosa (200 OK):**
        ```json
        [
            {
                "id": 1,
                "nombre": "Juan Pérez",
                "email": "juan@email.com",
                "telefono": "555-1234"
            }
        ]
        ```

*   **`POST /api/clientes`**
    *   **Descripción:** Crea un nuevo cliente.
    *   **Body (JSON):**
        ```json
        {
            "nombre": "Nuevo Cliente",
            "email": "nuevo@email.com",
            "telefono": "555-9876"
        }
        ```
    *   **Respuesta Exitosa (201 Created):** El objeto del cliente recién creado con su `id`.

*   **`PUT /api/clientes/{id}`**
    *   **Descripción:** Actualiza los datos de un cliente existente por su ID.
    *   **Body (JSON):**
        ```json
        {
            "nombre": "Cliente Actualizado",
            "email": "actualizado@email.com",
            "telefono": "555-5555"
        }
        ```
    *   **Respuesta Exitosa (200 OK):** El objeto del cliente con los datos actualizados.
    *   **Respuesta de Error (404 Not Found):** Si el cliente con el `id` especificado no existe.
