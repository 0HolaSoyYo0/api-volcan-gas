ALTER TABLE productos
    ADD precio_nuevo DECIMAL NULL;

ALTER TABLE productos
    ADD precio_recarga DECIMAL NULL;

ALTER TABLE productos
    DROP COLUMN precio;

ALTER TABLE productos
    DROP COLUMN id;

ALTER TABLE productos
    MODIFY capacidad INT NULL;

ALTER TABLE productos
    MODIFY descripcion VARCHAR(255);

ALTER TABLE productos
    MODIFY descripcion VARCHAR(255) NULL;

ALTER TABLE productos
    ADD id BIGINT AUTO_INCREMENT NOT NULL PRIMARY KEY;

ALTER TABLE productos
    MODIFY nombre VARCHAR(255);

ALTER TABLE productos
    MODIFY nombre VARCHAR(255) NULL;