CREATE DATABASE IF NOT EXISTS bd2_castro;
USE bd2_castro;

-- Crear tabla proveedores
CREATE TABLE proveedores (
                             id INT AUTO_INCREMENT PRIMARY KEY,
                             nombre_proveedor VARCHAR(100),
                             direccion VARCHAR(150),
                             apoderado_legal VARCHAR(100)
);

-- Insertar nuevos proveedores diferentes
INSERT INTO proveedores (nombre_proveedor, direccion, apoderado_legal) VALUES
                                                                           ('ElectroTech Solutions', 'Calle Las Magnolias 245', 'María Fernández'),
                                                                           ('Global Hardware Corp', 'Av. Los Constructores 789', 'Roberto Jiménez'),
                                                                           ('Innovation Systems', 'Jr. Tecnología 101', 'Carmen Vargas');

-- Crear tabla productos
CREATE TABLE productos (
                           id INT AUTO_INCREMENT PRIMARY KEY,
                           nombre_producto VARCHAR(100),
                           cantidad INT,
                           precio_unitario DECIMAL(10,2),
                           proveedor_id INT,
                           FOREIGN KEY (proveedor_id) REFERENCES proveedores(id)
);

-- Insertar nuevos productos diferentes
INSERT INTO productos (nombre_producto, cantidad, precio_unitario, proveedor_id) VALUES
                                                                                     ('Laptop Ultrabook i7', 25, 899.99, 1),
                                                                                     ('Monitor Curvo 27" 4K', 40, 349.50, 2),
                                                                                     ('Tablet Android Pro', 60, 199.99, 3),
                                                                                     ('Impresora Láser Color', 15, 179.00, 1),
                                                                                     ('Router WiFi 6', 35, 89.99, 2),
                                                                                     ('Disco SSD 1TB NVMe', 50, 79.99, 3);