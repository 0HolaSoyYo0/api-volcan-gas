-- Los identificadores quedan como valores independientes, sin relaciones
-- físicas. Se permiten NULL cuando una venta aún no tiene esos datos.
ALTER TABLE clientes
    MODIFY COLUMN comuna_id INT UNSIGNED NULL DEFAULT NULL,
    MODIFY COLUMN rol_id TINYINT UNSIGNED NULL DEFAULT NULL;

ALTER TABLE ventas
    MODIFY COLUMN cliente_id BIGINT UNSIGNED NULL DEFAULT NULL,
    MODIFY COLUMN producto_id BIGINT UNSIGNED NULL DEFAULT NULL;
