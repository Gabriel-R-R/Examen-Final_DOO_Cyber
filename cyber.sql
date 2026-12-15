
DROP DATABASE IF EXISTS cyber;

CREATE DATABASE cyber;
USE cyber;

-- Tipos de servicio (para saber de qué tipo es cada uno)
CREATE TABLE tipo_servicio (
                               id INT PRIMARY KEY,
                               nombre VARCHAR(20) NOT NULL
);

-- Datos iniciales: la aplicación necesita que estos tres tipos existan.
-- Los id 1, 2 y 3 son los que usarán los DAO.
INSERT INTO tipo_servicio (id, nombre) VALUES (1, 'Sesión PC');
INSERT INTO tipo_servicio (id, nombre) VALUES (2, 'Sesión Consola');
INSERT INTO tipo_servicio (id, nombre) VALUES (3, 'Impresión');

-- Clientes (un cliente puede tener varios servicios)
CREATE TABLE cliente (
                         id INT AUTO_INCREMENT PRIMARY KEY,
                         nombre VARCHAR(50) NOT NULL,
                         telefono VARCHAR(9) NOT NULL
);

-- Datos de todos los servicios
CREATE TABLE servicio (
                          id INT AUTO_INCREMENT PRIMARY KEY,
                          codigo VARCHAR(10) NOT NULL UNIQUE,
                          descripcion VARCHAR(100) NOT NULL,
                          estado VARCHAR(20) NOT NULL,
                          tipo_id INT NOT NULL,
                          cliente_id INT NOT NULL,
                          FOREIGN KEY (tipo_id) REFERENCES tipo_servicio(id),
                          FOREIGN KEY (cliente_id) REFERENCES cliente(id)
);

-- Datos que solo tienen las PC
CREATE TABLE sesion_pc (
                           servicio_id INT PRIMARY KEY,
                           horas INT NOT NULL,
                           perfil VARCHAR(10) NOT NULL,
                           FOREIGN KEY (servicio_id) REFERENCES servicio(id)
);

-- Datos que solo tienen las  consola
CREATE TABLE sesion_consola (
                                servicio_id INT PRIMARY KEY,
                                horas INT NOT NULL,
                                controles INT NOT NULL,
                                FOREIGN KEY (servicio_id) REFERENCES servicio(id)
);

-- Datos que solo tienen las impresiones
CREATE TABLE impresion (
                           servicio_id INT PRIMARY KEY,
                           paginas INT NOT NULL,
                           a_color BOOLEAN NOT NULL,
                           FOREIGN KEY (servicio_id) REFERENCES servicio(id)
);