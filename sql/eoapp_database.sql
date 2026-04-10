-- ============================================================
-- Base de datos: EoApp - Aplicación de Gastos Personales
-- Autor: [Tu Nombre]
-- Fecha: 2026
-- ============================================================

CREATE DATABASE IF NOT EXISTS eoapp_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE eoapp_db;

-- Tabla: categorias
CREATE TABLE IF NOT EXISTS categorias (
    id_categoria    INT AUTO_INCREMENT PRIMARY KEY,
    nombre          VARCHAR(100) NOT NULL,
    descripcion     VARCHAR(255),
    fecha_creacion  DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- Tabla: usuarios
CREATE TABLE IF NOT EXISTS usuarios (
    id_usuario      INT AUTO_INCREMENT PRIMARY KEY,
    nombre          VARCHAR(100) NOT NULL,
    apellido        VARCHAR(100) NOT NULL,
    correo          VARCHAR(150) NOT NULL UNIQUE,
    contrasena      VARCHAR(255) NOT NULL,
    fecha_registro  DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- Tabla: gastos
CREATE TABLE IF NOT EXISTS gastos (
    id_gasto        INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario      INT NOT NULL,
    id_categoria    INT NOT NULL,
    descripcion     VARCHAR(255) NOT NULL,
    monto           DECIMAL(12, 2) NOT NULL,
    fecha_gasto     DATE NOT NULL,
    fecha_registro  DATETIME DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_gasto_usuario   FOREIGN KEY (id_usuario)   REFERENCES usuarios(id_usuario)  ON DELETE CASCADE,
    CONSTRAINT fk_gasto_categoria FOREIGN KEY (id_categoria) REFERENCES categorias(id_categoria) ON DELETE RESTRICT
);

-- ============================================================
-- Datos iniciales de prueba
-- ============================================================

INSERT INTO categorias (nombre, descripcion) VALUES
('Alimentación',   'Gastos en comida y bebidas'),
('Transporte',     'Gastos en movilidad y transporte'),
('Salud',          'Gastos médicos y farmacia'),
('Entretenimiento','Ocio, cine, juegos y diversión'),
('Educación',      'Cursos, libros y materiales educativos'),
('Servicios',      'Servicios públicos y suscripciones');

INSERT INTO usuarios (nombre, apellido, correo, contrasena) VALUES
('Juan', 'Pérez', 'juan.perez@correo.com', '1234');

INSERT INTO gastos (id_usuario, id_categoria, descripcion, monto, fecha_gasto) VALUES
(1, 1, 'Almuerzo restaurante',    25000.00, '2026-04-01'),
(1, 2, 'Bus mensual',             80000.00, '2026-04-01'),
(1, 3, 'Medicamentos gripa',      35000.00, '2026-04-03'),
(1, 4, 'Cine con amigos',         28000.00, '2026-04-05'),
(1, 5, 'Curso de Java online',   150000.00, '2026-04-06');
