-- 1. Entidad relacionada: CATEGORIA
CREATE TABLE categoria (
    id_categoria NUMBER(2) PRIMARY KEY,
    nombre_categoria VARCHAR2(50) NOT NULL
);

INSERT INTO categoria VALUES (1, 'Panadería Tradicional');
INSERT INTO categoria VALUES (2, 'Pastelería Fría');
INSERT INTO categoria VALUES (3, 'Bollería Dulce');
INSERT INTO categoria VALUES (4, 'Línea Saludable');

-- 2. Tabla catálogo para subclases: TIPO_PRODUCTO
CREATE TABLE tipo_producto (
     id_tipo NUMBER(2) PRIMARY KEY,
     nombre_tipo VARCHAR2(20) NOT NULL
);

INSERT INTO tipo_producto VALUES (1, 'Pan');
INSERT INTO tipo_producto VALUES (2, 'Pastel');

-- 3. Tabla principal: PRODUCTO
CREATE TABLE producto (
    codigo VARCHAR2(10) PRIMARY KEY,
    id_tipo NUMBER(2) NOT NULL,
    id_categoria NUMBER(2) NOT NULL,
    nombre VARCHAR2(50) NOT NULL,
    estado VARCHAR2(20) NOT NULL,
    precio_base NUMBER(10) NOT NULL,
    stock NUMBER(5) NOT NULL,

-- Columnas de Pan
    peso NUMBER(6,2),
    es_industrial NUMBER(1),

    porcion NUMBER(3),
    horneado NUMBER(1),
    CONSTRAINT fk_prod_tipo FOREIGN KEY (id_tipo) REFERENCES tipo_producto(id_tipo),
    CONSTRAINT fk_prod_cat FOREIGN KEY (id_categoria) REFERENCES categoria(id_categoria)
);

-- 4. Datos iniciales de prueba
INSERT INTO producto VALUES ('PAN-101', 1, 1, 'Marraqueta Crujiente', 'Disponible', 1800, 40, 1.0, 0, NULL, NULL);
INSERT INTO producto VALUES ('PAN-102', 1, 4, 'Pan Integral Semillas', 'Disponible', 2400, 15, 0.75, 1, NULL, NULL);
INSERT INTO producto VALUES ('PAS-201', 2, 2, 'Torta Tres Leches', 'Disponible', 18500, 5, NULL, NULL, 12, 1);
INSERT INTO producto VALUES ('PAS-202', 2, 3, 'Kuchen de Frambuesa', 'En preparación', 12000, 8, NULL, NULL, 6, 1);

COMMIT;