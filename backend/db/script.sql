CREATE TABLE categorias (
                            id BIGSERIAL PRIMARY KEY,
                            nombre VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE productos (
                           id BIGSERIAL PRIMARY KEY,
                           nombre VARCHAR(100) NOT NULL,
                           marca VARCHAR(50),
                           unidad_base VARCHAR(20) NOT NULL DEFAULT 'UNIDAD',
                           estado BOOLEAN NOT NULL DEFAULT TRUE,
                           created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                           updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                           categoria_id BIGINT NOT NULL,

                           CONSTRAINT fk_producto_categoria
                               FOREIGN KEY (categoria_id)
                                   REFERENCES categorias(id)
                                   ON DELETE RESTRICT
                                   ON UPDATE CASCADE
);

CREATE TABLE imagenes (
                          id BIGSERIAL PRIMARY KEY,
                          url TEXT NOT NULL,
                          principal BOOLEAN DEFAULT FALSE,
                          producto_id BIGINT NOT NULL,

                          CONSTRAINT fk_imagen_producto
                              FOREIGN KEY (producto_id)
                                  REFERENCES productos(id)
                                  ON DELETE CASCADE
                                  ON UPDATE CASCADE
);

CREATE TABLE producto_presentaciones (
                                         id BIGSERIAL PRIMARY KEY,
                                         sku VARCHAR(50) NOT NULL UNIQUE,
                                         nombre VARCHAR(100) NOT NULL,
                                         descripcion TEXT,
                                         cantidad NUMERIC(10, 3) NOT NULL DEFAULT 1.000,
                                         unidad_medida VARCHAR(20) NOT NULL DEFAULT 'UNIDAD',
                                         precio_compra NUMERIC(10, 2) NOT NULL DEFAULT 0.00,
                                         precio_venta NUMERIC(10, 2) NOT NULL DEFAULT 0.00,
                                         stock INTEGER NOT NULL DEFAULT 0,
                                         stock_minimo INTEGER DEFAULT 0,
                                         codigo_barra VARCHAR(50),
                                         estado BOOLEAN NOT NULL DEFAULT TRUE,
                                         created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                         updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                         producto_id BIGINT NOT NULL,

                                         CONSTRAINT fk_presentacion_producto
                                             FOREIGN KEY (producto_id)
                                                 REFERENCES productos(id)
                                                 ON DELETE CASCADE
                                                 ON UPDATE CASCADE,

                                         CONSTRAINT chk_precio_venta_positivo
                                             CHECK (precio_venta >= 0),

                                         CONSTRAINT chk_precio_compra_positivo
                                             CHECK (precio_compra >= 0),

                                         CONSTRAINT chk_stock_no_negativo
                                             CHECK (stock >= 0),

                                         CONSTRAINT chk_cantidad_positiva
                                             CHECK (cantidad > 0)
);

CREATE TABLE promociones (
                             id BIGSERIAL PRIMARY KEY,
                             nombre VARCHAR(150) NOT NULL,
                             descripcion TEXT,
                             tipo_promocion VARCHAR(30) NOT NULL,
                             cantidad_minima INTEGER,
                             precio_combo NUMERIC(10, 2),
                             porcentaje_descuento NUMERIC(5, 2),
                             monto_descuento NUMERIC(10, 2),
                             cantidad_lleva INTEGER,
                             cantidad_paga INTEGER,
                             cantidad_mayoreo_minima INTEGER,
                             precio_unitario_mayoreo NUMERIC(10, 2),
                             fecha_inicio TIMESTAMP,
                             fecha_fin TIMESTAMP,
                             estado BOOLEAN NOT NULL DEFAULT TRUE,
                             created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                             updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                             presentacion_id BIGINT NOT NULL,

                             CONSTRAINT fk_promocion_presentacion
                                 FOREIGN KEY (presentacion_id)
                                     REFERENCES producto_presentaciones(id)
                                     ON DELETE CASCADE
                                     ON UPDATE CASCADE,

                             CONSTRAINT chk_porcentaje_descuento_rango
                                 CHECK (porcentaje_descuento IS NULL OR (porcentaje_descuento >= 0 AND porcentaje_descuento <= 100)),

                             CONSTRAINT chk_fecha_vigencia
                                 CHECK (fecha_fin IS NULL OR fecha_inicio IS NULL OR fecha_fin >= fecha_inicio)
);

CREATE INDEX idx_productos_categoria_id ON productos(categoria_id);
CREATE INDEX idx_productos_estado ON productos(estado);
CREATE INDEX idx_productos_nombre ON productos(nombre);

CREATE INDEX idx_imagenes_producto_id ON imagenes(producto_id);
CREATE INDEX idx_imagenes_principal ON imagenes(principal);

CREATE INDEX idx_presentaciones_producto_id ON producto_presentaciones(producto_id);
CREATE INDEX idx_presentaciones_sku ON producto_presentaciones(sku);
CREATE INDEX idx_presentaciones_codigo_barra ON producto_presentaciones(codigo_barra);
CREATE INDEX idx_presentaciones_estado ON producto_presentaciones(estado);

CREATE INDEX idx_promociones_presentacion_id ON promociones(presentacion_id);
CREATE INDEX idx_promociones_estado ON promociones(estado);
CREATE INDEX idx_promociones_tipo ON promociones(tipo_promocion);
CREATE INDEX idx_promociones_fechas ON promociones(fecha_inicio, fecha_fin);