-- Base de datos del sistema Sport Moda, Gestión de Inventario
CREATE DATABASE IF NOT EXISTS sportmoda_db
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE sportmoda_db;

-- Tabla categoria
CREATE TABLE IF NOT EXISTS categoria (
    id_categoria INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL UNIQUE,
    descripcion VARCHAR(255),
    estado BOOLEAN NOT NULL DEFAULT TRUE
);

-- Tabla producto (cada producto pertenece a una categoría existente)
CREATE TABLE IF NOT EXISTS producto (
    id_producto INT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(30) NOT NULL UNIQUE,
    nombre VARCHAR(150) NOT NULL,
    talla VARCHAR(10),
    color VARCHAR(40),
    precio_venta DECIMAL(12,2) NOT NULL,
    stock_actual INT NOT NULL DEFAULT 0,
    stock_minimo INT NOT NULL DEFAULT 0,
    id_categoria INT NOT NULL,
    estado BOOLEAN NOT NULL DEFAULT TRUE,

    CONSTRAINT fk_producto_categoria
        FOREIGN KEY (id_categoria)
        REFERENCES categoria(id_categoria),

    CONSTRAINT chk_precio_venta CHECK (precio_venta >= 0),
    CONSTRAINT chk_stock_actual CHECK (stock_actual >= 0),
    CONSTRAINT chk_stock_minimo CHECK (stock_minimo >= 0)
);

-- Datos de prueba
INSERT INTO categoria (nombre, descripcion) VALUES
('Camisetas', 'Camisetas y camisas casuales'),
('Jeans', 'Pantalones de jean para dama y caballero'),
('Chaquetas', 'Chaquetas y abrigos casuales'),
('Accesorios', 'Gorras, cinturones y bolsos');

INSERT INTO producto
(codigo, nombre, talla, color, precio_venta, stock_actual, stock_minimo, id_categoria)
VALUES
('SM-001', 'Camiseta básica', 'M', 'Blanco', 45000, 32, 10,
 (SELECT id_categoria FROM categoria WHERE nombre = 'Camisetas')),
('SM-002', 'Jean clásico', '32', 'Azul', 50000, 4, 5,
 (SELECT id_categoria FROM categoria WHERE nombre = 'Jeans')),
('SM-003', 'Chaqueta casual', 'L', 'Negro', 129000, 18, 5,
 (SELECT id_categoria FROM categoria WHERE nombre = 'Chaquetas'));

-- Consulta de verificación de la relación entre tablas
SELECT p.id_producto, p.codigo, p.nombre AS producto, c.nombre AS categoria,
       p.talla, p.color, p.precio_venta, p.stock_actual
FROM producto p
INNER JOIN categoria c ON p.id_categoria = c.id_categoria;

-- Productos con stock bajo
SELECT codigo, nombre, stock_actual, stock_minimo
FROM producto
WHERE stock_actual <= stock_minimo AND estado = TRUE;
