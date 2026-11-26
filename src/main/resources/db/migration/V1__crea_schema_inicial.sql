-- Esquema inicial. Los identificadores de cliente/producto en ventas y
-- comuna/rol en clientes son datos escalares; no se crean claves foráneas.
CREATE TABLE productos (
    producto_id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
    nombre VARCHAR(150) NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    capacidad INT UNSIGNED NOT NULL,
    descripcion TEXT NOT NULL,
    imagen VARCHAR(255) NULL,
    PRIMARY KEY (producto_id)
) ENGINE=InnoDB;

CREATE TABLE clientes (
    cliente_id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
    rut VARCHAR(10) NOT NULL,
    nombre VARCHAR(50) NOT NULL,
    apellido VARCHAR(50) NOT NULL,
    email VARCHAR(255) NOT NULL,
    telefono VARCHAR(15) NOT NULL,
    contrasena VARCHAR(255) NOT NULL,
    direccion VARCHAR(255) NOT NULL,
    creado_en TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    comuna_id INT UNSIGNED NOT NULL,
    rol_id TINYINT UNSIGNED NOT NULL,
    PRIMARY KEY (cliente_id),
    UNIQUE KEY uk_cliente_rut (rut),
    UNIQUE KEY uk_cliente_email (email)
) ENGINE=InnoDB;

CREATE TABLE ventas (
    venta_id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
    cliente_id BIGINT UNSIGNED NOT NULL,
    producto_id BIGINT UNSIGNED NOT NULL,
    cantidad INT UNSIGNED NOT NULL,
    precio_unitario DECIMAL(10,2) NOT NULL,
    subtotal DECIMAL(12,2) NOT NULL,
    total DECIMAL(12,2) NOT NULL,
    fecha TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    tipo_pago VARCHAR(50) NULL,
    fecha_pago TIMESTAMP NULL,
    PRIMARY KEY (venta_id)
) ENGINE=InnoDB;
