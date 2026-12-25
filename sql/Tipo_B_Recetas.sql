-- Práctica tipo B: Recetario de cocina
-- Ejecutar una vez en MySQL 8.0.16+; no borra bases ni tablas existentes.
CREATE DATABASE IF NOT EXISTS repaso_recetas CHARACTER SET utf8mb4;
USE repaso_recetas;

CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario VARCHAR(50) NOT NULL UNIQUE,
    password CHAR(64) NOT NULL
);

CREATE TABLE recetas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(80) NOT NULL,
    ingrediente VARCHAR(100) NOT NULL,
    porciones INT NOT NULL CHECK (porciones BETWEEN 1 AND 20),
    dificultad VARCHAR(20) NOT NULL
        CHECK (dificultad IN ('Básica', 'Media', 'Avanzada'))
);

-- Credenciales ficticias para práctica local. No usar SHA2 sin sal en producción.
INSERT INTO usuarios (usuario, password) VALUES
    ('cocina', SHA2('cocina123', 256)),
    ('recetas', SHA2('recetas123', 256));

INSERT INTO recetas (nombre, ingrediente, porciones, dificultad) VALUES
    ('Sopa de zapallo', 'Zapallo', 4, 'Básica'),
    ('Risotto', 'Arroz', 2, 'Media'),
    ('Tarta de manzana', 'Manzana', 8, 'Avanzada'),
    ('Ensalada andina', 'Quinua', 3, 'Básica'),
    ('Pasta al pesto', 'Albahaca', 5, 'Media');

SELECT id, usuario FROM usuarios;
SELECT * FROM recetas ORDER BY id;
