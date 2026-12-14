CREATE DATABASE zona_sur;
USE zona_sur;

CREATE TABLE cliente (
    rut VARCHAR(15) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    telefono VARCHAR(20) NOT NULL,
    correo VARCHAR(100)
);




CREATE TABLE vehiculo (
    patente VARCHAR(15) PRIMARY KEY,
    marca VARCHAR(50) NOT NULL,
    modelo VARCHAR(50) NOT NULL,
    anio INT NOT NULL,
    kilometraje DOUBLE NOT NULL,
    descripcion_servicio VARCHAR(255) NOT NULL,
    mano_obra_estimada DOUBLE NOT NULL,
    fecha_ingreso DATE NOT NULL,
    estado VARCHAR(50) NOT NULL,
    tipo VARCHAR(30) NOT NULL,
    num_puertas INT NULL,
    transmicion VARCHAR(30) NULL,
    traccion VARCHAR(30) NULL,
    capacidad_carga DOUBLE NULL,
    rut_cliente VARCHAR(15) NULL,
    CONSTRAINT fk_vehiculo_cliente FOREIGN KEY (rut_cliente) REFERENCES cliente(rut)
);