-- Evoluciona el precio único a precios de producto nuevo y recarga,
-- inicializando ambos con el precio vigente para no perder información.
ALTER TABLE productos
    ADD COLUMN precio_nuevo DECIMAL(12,0) NULL,
    ADD COLUMN precio_recarga DECIMAL(12,0) NULL;

UPDATE productos
SET precio_nuevo = precio,
    precio_recarga = precio;

ALTER TABLE productos DROP COLUMN precio;
