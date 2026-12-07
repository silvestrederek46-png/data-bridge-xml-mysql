CREATE DATABASE IF NOT EXISTS logistica;
USE logistica;

CREATE TABLE IF NOT EXISTS envios (
    codigo VARCHAR(50) PRIMARY KEY,
    origen VARCHAR(100),
    destino VARCHAR(100)
    );