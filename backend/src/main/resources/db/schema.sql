-- ============================================================
-- Modulo 1: Recepcion - Taller Mecanico
-- Motor: PostgreSQL
-- ============================================================

CREATE TABLE IF NOT EXISTS cliente (
    id                      BIGSERIAL PRIMARY KEY,
    tipo_identificacion     VARCHAR(20)  NOT NULL,
    numero_identificacion   VARCHAR(20)  NOT NULL,
    nombres                 VARCHAR(100) NOT NULL,
    apellidos               VARCHAR(100) NOT NULL,
    telefono                VARCHAR(20),
    email                   VARCHAR(100),
    direccion               VARCHAR(200),
    estado                  VARCHAR(20)  NOT NULL DEFAULT 'ACTIVO',
    fecha_creacion          TIMESTAMP    NOT NULL,
    usuario_creacion        VARCHAR(60)  NOT NULL,
    fecha_modificacion      TIMESTAMP,
    usuario_modificacion    VARCHAR(60),
    CONSTRAINT uk_cliente_identificacion UNIQUE (numero_identificacion)
);

CREATE INDEX IF NOT EXISTS idx_cliente_nombres ON cliente (nombres);
CREATE INDEX IF NOT EXISTS idx_cliente_estado ON cliente (estado);

CREATE TABLE IF NOT EXISTS vehiculo (
    id                      BIGSERIAL PRIMARY KEY,
    placa                   VARCHAR(15)  NOT NULL,
    marca                   VARCHAR(60)  NOT NULL,
    modelo                  VARCHAR(60)  NOT NULL,
    anio                    INTEGER,
    color                   VARCHAR(30),
    tipo_vehiculo           VARCHAR(30),
    kilometraje_actual      INTEGER,
    cliente_id              BIGINT       NOT NULL,
    estado                  VARCHAR(20)  NOT NULL DEFAULT 'ACTIVO',
    fecha_creacion          TIMESTAMP    NOT NULL,
    usuario_creacion        VARCHAR(60)  NOT NULL,
    fecha_modificacion      TIMESTAMP,
    usuario_modificacion    VARCHAR(60),
    CONSTRAINT uk_vehiculo_placa UNIQUE (placa),
    CONSTRAINT fk_vehiculo_cliente FOREIGN KEY (cliente_id) REFERENCES cliente (id)
);

CREATE INDEX IF NOT EXISTS idx_vehiculo_cliente ON vehiculo (cliente_id);
CREATE INDEX IF NOT EXISTS idx_vehiculo_placa ON vehiculo (placa);

CREATE TABLE IF NOT EXISTS historial_vehiculo (
    id                      BIGSERIAL PRIMARY KEY,
    vehiculo_id             BIGINT       NOT NULL,
    fecha_servicio          DATE         NOT NULL,
    tipo_servicio           VARCHAR(60)  NOT NULL,
    descripcion             VARCHAR(500),
    kilometraje             INTEGER,
    costo                   NUMERIC(12,2),
    mecanico_responsable    VARCHAR(100),
    estado                  VARCHAR(20)  NOT NULL DEFAULT 'ACTIVO',
    fecha_creacion          TIMESTAMP    NOT NULL,
    usuario_creacion        VARCHAR(60)  NOT NULL,
    fecha_modificacion      TIMESTAMP,
    usuario_modificacion    VARCHAR(60),
    CONSTRAINT fk_historial_vehiculo FOREIGN KEY (vehiculo_id) REFERENCES vehiculo (id)
);

CREATE INDEX IF NOT EXISTS idx_historial_vehiculo ON historial_vehiculo (vehiculo_id);
CREATE INDEX IF NOT EXISTS idx_historial_fecha ON historial_vehiculo (fecha_servicio);

CREATE TABLE IF NOT EXISTS agenda (
    id                      BIGSERIAL PRIMARY KEY,
    cliente_id              BIGINT       NOT NULL,
    vehiculo_id             BIGINT       NOT NULL,
    fecha_cita              DATE         NOT NULL,
    hora_cita               TIME         NOT NULL,
    motivo                  VARCHAR(200) NOT NULL,
    observaciones           VARCHAR(500),
    estado                  VARCHAR(20)  NOT NULL DEFAULT 'PENDIENTE',
    fecha_creacion          TIMESTAMP    NOT NULL,
    usuario_creacion        VARCHAR(60)  NOT NULL,
    fecha_modificacion      TIMESTAMP,
    usuario_modificacion    VARCHAR(60),
    CONSTRAINT fk_agenda_cliente FOREIGN KEY (cliente_id) REFERENCES cliente (id),
    CONSTRAINT fk_agenda_vehiculo FOREIGN KEY (vehiculo_id) REFERENCES vehiculo (id)
);

CREATE INDEX IF NOT EXISTS idx_agenda_fecha ON agenda (fecha_cita);
CREATE INDEX IF NOT EXISTS idx_agenda_estado ON agenda (estado);

CREATE TABLE IF NOT EXISTS orden_trabajo (
    id                      BIGSERIAL PRIMARY KEY,
    numero_orden            VARCHAR(20)  NOT NULL,
    vehiculo_id             BIGINT       NOT NULL,
    fecha_ingreso           TIMESTAMP    NOT NULL,
    fecha_entrega_estimada  TIMESTAMP,
    fecha_entrega_real      TIMESTAMP,
    kilometraje_ingreso     INTEGER,
    diagnostico_inicial     VARCHAR(1000),
    mecanico_asignado       VARCHAR(100),
    observaciones           VARCHAR(500),
    total                   NUMERIC(12,2) NOT NULL DEFAULT 0,
    estado                  VARCHAR(20)  NOT NULL DEFAULT 'RECIBIDO',
    fecha_creacion          TIMESTAMP    NOT NULL,
    usuario_creacion        VARCHAR(60)  NOT NULL,
    fecha_modificacion      TIMESTAMP,
    usuario_modificacion    VARCHAR(60),
    CONSTRAINT uk_orden_trabajo_numero UNIQUE (numero_orden),
    CONSTRAINT fk_orden_trabajo_vehiculo FOREIGN KEY (vehiculo_id) REFERENCES vehiculo (id)
);

CREATE INDEX IF NOT EXISTS idx_orden_trabajo_vehiculo ON orden_trabajo (vehiculo_id);
CREATE INDEX IF NOT EXISTS idx_orden_trabajo_estado ON orden_trabajo (estado);

CREATE TABLE IF NOT EXISTS orden_trabajo_detalle (
    id                      BIGSERIAL PRIMARY KEY,
    orden_trabajo_id        BIGINT       NOT NULL,
    orden_index             INTEGER,
    descripcion             VARCHAR(200) NOT NULL,
    cantidad                INTEGER      NOT NULL,
    precio_unitario         NUMERIC(12,2) NOT NULL,
    subtotal                NUMERIC(12,2) NOT NULL,
    CONSTRAINT fk_detalle_orden_trabajo FOREIGN KEY (orden_trabajo_id) REFERENCES orden_trabajo (id)
);

CREATE INDEX IF NOT EXISTS idx_detalle_orden ON orden_trabajo_detalle (orden_trabajo_id);
