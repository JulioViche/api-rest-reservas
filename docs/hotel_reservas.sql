-- Creación de la base de datos
CREATE DATABASE IF NOT EXISTS hotel_reservas;

-- Usar la base de datos recién creada
USE hotel_reservas;

-- Creación de la tabla: clientes
CREATE TABLE IF NOT EXISTS clientes (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    telefono VARCHAR(20)
);
