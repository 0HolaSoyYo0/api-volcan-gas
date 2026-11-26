-- Ajusta tamaños a formatos reales: RUT chileno con separadores, teléfono
-- internacional y nombre/apellido individual. Se preservan NOT NULL y UNIQUE.
ALTER TABLE clientes
    MODIFY COLUMN rut VARCHAR(12) NOT NULL,
    MODIFY COLUMN nombre VARCHAR(60) NOT NULL,
    MODIFY COLUMN apellido VARCHAR(60) NOT NULL,
    MODIFY COLUMN telefono VARCHAR(20) NOT NULL;
