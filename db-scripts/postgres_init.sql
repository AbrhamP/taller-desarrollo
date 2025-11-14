-- No crear la base de datos, Docker ya crea db_producto.
-- Solo crear la tabla dentro de esa base ya existente.

CREATE TABLE IF NOT EXISTS producto (
  id_producto SERIAL PRIMARY KEY,
  nombre VARCHAR(255),
  precio NUMERIC
);

INSERT INTO producto (nombre, precio)
VALUES 
  ('Manzana', 0.5),
  ('Pan', 1.2),
  ('Leche', 0.9);
