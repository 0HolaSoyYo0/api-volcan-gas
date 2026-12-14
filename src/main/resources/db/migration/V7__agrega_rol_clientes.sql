-- Agrega columna rol para autenticación JWT y autorización por perfil (USER / ADMIN).
ALTER TABLE clientes
    ADD COLUMN rol VARCHAR(20) NOT NULL DEFAULT 'USER';
