
package com.paleteria.pos.dao;

import com.paleteria.pos.db.Db;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RecetaDao {
    public static class Item { public long ingredienteId; public double cantidad; }

    public List<Item> getItems(long productoId, Long tamanioId) throws Exception {
        String sql = "SELECT ri.ingrediente_id, ri.cantidad FROM receta r JOIN receta_item ri ON ri.receta_id = r.id " +
                "WHERE r.producto_id=? AND ( (r.tamanio_id IS NULL AND ? IS NULL) OR r.tamanio_id = ? )";
        try (Connection conn = Db.get(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, productoId);
            if (tamanioId == null) {
                ps.setNull(2, Types.INTEGER);
                ps.setNull(3, Types.INTEGER);
            } else {
                ps.setNull(2, Types.INTEGER);
                ps.setLong(3, tamanioId);
            }
            ResultSet rs = ps.executeQuery();
            List<Item> list = new ArrayList<>();
            while (rs.next()) {
                Item it = new Item();
                it.ingredienteId = rs.getLong(1);
                it.cantidad = rs.getDouble(2);
                list.add(it);
            }
            return list;
        }
    }
}
