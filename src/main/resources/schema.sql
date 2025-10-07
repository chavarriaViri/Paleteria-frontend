
CREATE TABLE IF NOT EXISTS sabor (id INTEGER PRIMARY KEY, nombre TEXT UNIQUE, tipo TEXT CHECK(tipo IN ('agua','leche','nieve','otros')));
CREATE TABLE IF NOT EXISTS tamanio (id INTEGER PRIMARY KEY, nombre TEXT UNIQUE, onzas INTEGER, unidad TEXT);
CREATE TABLE IF NOT EXISTS topping (id INTEGER PRIMARY KEY, nombre TEXT UNIQUE, costo_extra REAL, descuenta_ingrediente_id INTEGER);
CREATE TABLE IF NOT EXISTS ingrediente (id INTEGER PRIMARY KEY, nombre TEXT UNIQUE, unidad TEXT, costo_unitario REAL);
CREATE TABLE IF NOT EXISTS inventario (ingrediente_id INTEGER PRIMARY KEY, cantidad REAL, FOREIGN KEY(ingrediente_id) REFERENCES ingrediente(id));
CREATE TABLE IF NOT EXISTS producto (id INTEGER PRIMARY KEY, tipo TEXT CHECK(tipo IN ('paleta','vaso','litro','nieve','otro')), sabor_id INTEGER, activo INTEGER DEFAULT 1, FOREIGN KEY(sabor_id) REFERENCES sabor(id));
CREATE TABLE IF NOT EXISTS precio_producto (producto_id INTEGER, tamanio_id INTEGER, precio REAL, PRIMARY KEY(producto_id, tamanio_id), FOREIGN KEY(producto_id) REFERENCES producto(id), FOREIGN KEY(tamanio_id) REFERENCES tamanio(id));
CREATE TABLE IF NOT EXISTS receta (id INTEGER PRIMARY KEY, producto_id INTEGER, tamanio_id INTEGER, UNIQUE(producto_id, tamanio_id), FOREIGN KEY(producto_id) REFERENCES producto(id), FOREIGN KEY(tamanio_id) REFERENCES tamanio(id));
CREATE TABLE IF NOT EXISTS receta_item (id INTEGER PRIMARY KEY, receta_id INTEGER, ingrediente_id INTEGER, cantidad REAL, FOREIGN KEY(receta_id) REFERENCES receta(id), FOREIGN KEY(ingrediente_id) REFERENCES ingrediente(id));
CREATE TABLE IF NOT EXISTS lote_produccion (id INTEGER PRIMARY KEY, producto_id INTEGER, cantidad_objetivo REAL, unidad TEXT, fecha TEXT, FOREIGN KEY(producto_id) REFERENCES producto(id));
CREATE TABLE IF NOT EXISTS lote_insumo (id INTEGER PRIMARY KEY, lote_id INTEGER, ingrediente_id INTEGER, cantidad REAL, FOREIGN KEY(lote_id) REFERENCES lote_produccion(id), FOREIGN KEY(ingrediente_id) REFERENCES ingrediente(id));
CREATE TABLE IF NOT EXISTS venta (id INTEGER PRIMARY KEY, uuid TEXT UNIQUE, fecha TEXT, subtotal REAL, impuestos REAL, total REAL, usuario TEXT, estado TEXT);
CREATE TABLE IF NOT EXISTS venta_item (id INTEGER PRIMARY KEY, venta_id INTEGER, producto_id INTEGER, tamanio_id INTEGER, sabor_id INTEGER, cantidad INTEGER, precio_unitario REAL, descuento REAL DEFAULT 0, FOREIGN KEY(venta_id) REFERENCES venta(id), FOREIGN KEY(producto_id) REFERENCES producto(id), FOREIGN KEY(tamanio_id) REFERENCES tamanio(id), FOREIGN KEY(sabor_id) REFERENCES sabor(id));
CREATE TABLE IF NOT EXISTS venta_item_topping (id INTEGER PRIMARY KEY, venta_item_id INTEGER, topping_id INTEGER, cantidad INTEGER DEFAULT 1, FOREIGN KEY(venta_item_id) REFERENCES venta_item(id), FOREIGN KEY(topping_id) REFERENCES topping(id));
CREATE TABLE IF NOT EXISTS mov_inventario (id INTEGER PRIMARY KEY, fecha TEXT, ingrediente_id INTEGER, delta REAL, motivo TEXT, ref TEXT, FOREIGN KEY(ingrediente_id) REFERENCES ingrediente(id));
CREATE TABLE IF NOT EXISTS sync_log (id INTEGER PRIMARY KEY, entidad TEXT, entidad_id INTEGER, operacion TEXT, payload TEXT, fecha TEXT, enviado INTEGER DEFAULT 0);
