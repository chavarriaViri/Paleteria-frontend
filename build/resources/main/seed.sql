
INSERT OR IGNORE INTO sabor (id, nombre, tipo) VALUES (1,'Mango','agua'),(2,'Fresa','leche'),(3,'Limón','agua');
INSERT OR IGNORE INTO tamanio (id, nombre, onzas, unidad) VALUES (1,'Paleta', NULL, 'pza'),(2,'Vaso 12 oz', 12, 'oz'),(3,'Vaso 16 oz', 16, 'oz'),(4,'Litro', 33, 'oz');
INSERT OR IGNORE INTO ingrediente (id, nombre, unidad, costo_unitario) VALUES (1,'Base paleta mango','L',25.0),(2,'Base paleta fresa','L',28.0),(3,'Palitos de paleta','pza',0.30),(4,'Azúcar','kg',20.0),(5,'Agua natural','L',0.01);
INSERT OR IGNORE INTO inventario (ingrediente_id, cantidad) VALUES (1,10.0),(2,8.0),(3,200),(4,5.0),(5,50.0);
INSERT OR IGNORE INTO producto (id, tipo, sabor_id, activo) VALUES (1,'paleta',1,1),(2,'paleta',2,1);
INSERT OR IGNORE INTO precio_producto (producto_id, tamanio_id, precio) VALUES (1,1,18.00),(2,1,20.00);
INSERT OR IGNORE INTO receta (id, producto_id, tamanio_id) VALUES (1,1,NULL),(2,2,NULL);
INSERT OR IGNORE INTO receta_item (id, receta_id, ingrediente_id, cantidad) VALUES (1,1,1,0.08),(2,1,3,1),(3,2,2,0.085),(4,2,3,1);
