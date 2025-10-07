
package com.paleteria.pos.service;

import com.google.gson.Gson;
import com.paleteria.pos.dao.InventarioDao;
import com.paleteria.pos.dao.RecetaDao;
import com.paleteria.pos.dao.VentaDao;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public class VentaService {
    private final VentaDao ventaDao = new VentaDao();
    private final RecetaDao recetaDao = new RecetaDao();
    private final InventarioDao inventarioDao = new InventarioDao();
    private final Gson gson = new Gson();

    // Demo: vende 1 paleta de mango (producto_id=1, sabor_id=1), precio según seed (18.00)
    public long venderPaletaDemo() throws Exception {
        String uuid = UUID.randomUUID().toString();
        double subtotal = 18.00;
        double impuestos = 0.0;
        double total = 18.00;

        long ventaId = ventaDao.insertarVenta(uuid, Instant.now().toString(), subtotal, impuestos, total, "cajero1", "PENDIENTE");
        // venta_item: productoId=1 (paleta mango), tamanioId=null, saborId=1, cantidad=1
        ventaDao.insertarVentaItem(ventaId, 1L, null, 1L, 1, 18.00, 0.0);

        // Descontar inventario según receta
        List<RecetaDao.Item> bom = recetaDao.getItems(1L, null);
        for (RecetaDao.Item it : bom) {
            double consumo = it.cantidad * 1;
            inventarioDao.restar(it.ingredienteId, consumo);
            inventarioDao.logMovimiento(it.ingredienteId, -consumo, "VENTA", "venta#" + ventaId);
        }

        // Encolar sync
        SyncLogService.enqueue("venta", ventaId, "CREATE", gson.toJson(new SyncLogService.VentaMin(ventaId, uuid, total)));
        return ventaId;
    }
}
