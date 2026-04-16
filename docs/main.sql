-- main.sql: Resetea la base de datos hotel_reservas y agrega datos de prueba

-- Eliminar la base de datos si existe
drop database if exists hotel_reservas;

-- Crear la base de datos y usarla
create database hotel_reservas;
use hotel_reservas;

-- Crear tablas
CREATE TABLE IF NOT EXISTS hoteles (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    direccion VARCHAR(255) NOT NULL,
    estrellas INT,
    telefono VARCHAR(20)
);

CREATE TABLE IF NOT EXISTS clientes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    telefono VARCHAR(20)
);

CREATE TABLE IF NOT EXISTS reservas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    fecha_entrada DATE NOT NULL,
    fecha_salida DATE NOT NULL,
    num_huespedes INT DEFAULT 1,
    hotel_id INT NOT NULL,
    cliente_id INT NOT NULL,
    CONSTRAINT fk_reservas_hotel FOREIGN KEY (hotel_id) REFERENCES hoteles(id),
    CONSTRAINT fk_reservas_cliente FOREIGN KEY (cliente_id) REFERENCES clientes(id)
);

-- Insertar datos de prueba en hoteles
INSERT INTO hoteles (nombre, direccion, estrellas, telefono) VALUES
('Hotel Central', 'Av. Principal 123', 4, '555-1234'),
('Hotel Playa', 'Calle Mar 45', 5, '555-5678'),
('Hotel Sierra', 'Camino Montaña 8', 3, '555-8765');

-- Insertar datos de prueba en clientes
INSERT INTO clientes (nombre, email, telefono) VALUES
('Carlos Sánchez', 'carlos.sanchez@example.com', '600111222'),
('Laura Gómez', 'laura.gomez@example.com', '611222333'),
('Pedro Martínez', 'pedro.martinez@example.com', '622333444'),
('Sofía Fernández', 'sofia.fernandez@example.com', '633444555'),
('David López', 'david.lopez@example.com', '644555666');

-- Insertar datos de prueba en reservas
INSERT INTO reservas (fecha_entrada, fecha_salida, num_huespedes, hotel_id, cliente_id) VALUES
('2026-05-01', '2026-05-05', 2, 1, 1),
('2026-05-10', '2026-05-12', 1, 2, 2),
('2026-06-01', '2026-06-07', 3, 3, 3),
('2026-06-15', '2026-06-20', 2, 1, 4),
('2026-07-01', '2026-07-03', 1, 2, 5);
