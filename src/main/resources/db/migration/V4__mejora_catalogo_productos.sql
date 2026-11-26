-- Amplía los campos del catálogo y agrega estado. La longitud de nombre
-- admite descripciones identificativas; UNIQUE evita nombres duplicados.
ALTER TABLE productos
    MODIFY COLUMN nombre VARCHAR(300) NOT NULL,
    MODIFY COLUMN capacidad INT NULL,
    MODIFY COLUMN descripcion VARCHAR(500) NULL,
    ADD COLUMN estado INT NOT NULL DEFAULT 1,
    ADD UNIQUE KEY uk_productos_nombre (nombre);
