CREATE DATABASE IF NOT EXISTS db_operacion;
USE db_operacion;

CREATE TABLE IF NOT EXISTS operacion (
  id_operacion BIGINT AUTO_INCREMENT PRIMARY KEY,
  id_cliente BIGINT,
  tipo_operacion VARCHAR(255),
  total DOUBLE
);

INSERT INTO operacion (id_cliente, tipo_operacion, total) VALUES
  (100,'COMPRA',50.0),
  (101,'VENTA',20.0),
  (102,'COMPRA',10.5);
