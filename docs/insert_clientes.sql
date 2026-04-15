-- Script para insertar 5 clientes de ejemplo en la tabla 'clientes'

USE hotel_reservas;

INSERT INTO clientes (nombre, email, telefono) VALUES
('Carlos Sánchez', 'carlos.sanchez@example.com', '600111222'),
('Laura Gómez', 'laura.gomez@example.com', '611222333'),
('Pedro Martínez', 'pedro.martinez@example.com', '622333444'),
('Sofía Fernández', 'sofia.fernandez@example.com', '633444555'),
('David López', 'david.lopez@example.com', '644555666');
