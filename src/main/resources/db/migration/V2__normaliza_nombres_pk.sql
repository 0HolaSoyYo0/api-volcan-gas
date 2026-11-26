-- Unifica el nombre de las claves primarias en todas las tablas.
ALTER TABLE clientes RENAME COLUMN cliente_id TO id;
ALTER TABLE productos RENAME COLUMN producto_id TO id;
ALTER TABLE ventas RENAME COLUMN venta_id TO id;
