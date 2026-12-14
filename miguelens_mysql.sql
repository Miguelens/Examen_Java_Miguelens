CREATE DATABASE IF NOT EXISTS miguelens
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE miguelens;

CREATE TABLE IF NOT EXISTS cliente (
    rut VARCHAR(12) PRIMARY KEY,
    nombre VARCHAR(60) NOT NULL,
    apellido VARCHAR(60) NOT NULL,
    telefono VARCHAR(20) NOT NULL,
    correo_electronico VARCHAR(120) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS equipo (
    codigo VARCHAR(20) PRIMARY KEY,
    tipo_equipo ENUM('CAMARA', 'LENTE') NOT NULL,
    marca VARCHAR(60) NOT NULL,
    modelo VARCHAR(80) NOT NULL,
    estado ENUM('Disponible', 'Reservado', 'Arrendado', 'Mantencion')
        NOT NULL DEFAULT 'Disponible'
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS camara (
    codigo VARCHAR(20) PRIMARY KEY,
    resolucion INT NOT NULL,
    tipo_sensor ENUM('APS-C', 'Full Frame', 'Micro Cuatro Tercios') NOT NULL,
    CONSTRAINT fk_camara_equipo
        FOREIGN KEY (codigo) REFERENCES equipo(codigo)
        ON UPDATE CASCADE ON DELETE CASCADE,
    CONSTRAINT chk_camara_resolucion CHECK (resolucion BETWEEN 12 AND 60)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS lente (
    codigo VARCHAR(20) PRIMARY KEY,
    distancia_focal_maxima INT NOT NULL,
    apertura_maxima DECIMAL(3,1) NOT NULL,
    CONSTRAINT fk_lente_equipo
        FOREIGN KEY (codigo) REFERENCES equipo(codigo)
        ON UPDATE CASCADE ON DELETE CASCADE,
    CONSTRAINT chk_lente_focal CHECK (distancia_focal_maxima BETWEEN 10 AND 600),
    CONSTRAINT chk_lente_apertura CHECK (apertura_maxima BETWEEN 1.2 AND 6.3)
) ENGINE=InnoDB;

-- Relación de asignación vigente: un equipo puede estar asignado a un solo cliente,
-- y un cliente puede tener hasta cinco equipos.
CREATE TABLE IF NOT EXISTS cliente_equipo (
    codigo_equipo VARCHAR(20) PRIMARY KEY,
    rut_cliente VARCHAR(12) NOT NULL,
    fecha_asignacion DATE NOT NULL DEFAULT (CURRENT_DATE),
    CONSTRAINT fk_cliente_equipo_cliente
        FOREIGN KEY (rut_cliente) REFERENCES cliente(rut)
        ON UPDATE CASCADE ON DELETE CASCADE,
    CONSTRAINT fk_cliente_equipo_equipo
        FOREIGN KEY (codigo_equipo) REFERENCES equipo(codigo)
        ON UPDATE CASCADE ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE INDEX idx_cliente_equipo_rut ON cliente_equipo(rut_cliente);

-- La regla R2 también queda protegida en la base de datos.
DELIMITER $$
CREATE TRIGGER trg_cliente_max_5_equipos
BEFORE INSERT ON cliente_equipo
FOR EACH ROW
BEGIN
    IF (SELECT COUNT(*) FROM cliente_equipo WHERE rut_cliente = NEW.rut_cliente) >= 5 THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Un cliente no puede tener mas de 5 equipos asociados';
    END IF;
END$$
DELIMITER ;
