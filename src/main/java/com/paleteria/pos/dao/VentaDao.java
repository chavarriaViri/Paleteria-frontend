
package com.paleteria.pos.dao;

import com.paleteria.pos.db.Db;

import java.sql.*;

public class VentaDao {
    public long insertarVenta(String uuid, String fechaIso, double subtotal, double impuestos, double total, String usuario, String estado) throws Exception {
        try (Connection conn = Db.get()) {
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO venta(uuid, fecha, subtotal, impuestos, total, usuario, estado) VALUES(?,?,?,?,?,?,?)",
                    Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, uuid);
                ps.setString(2, fechaIso);
                ps.setDouble(3, subtotal);
                ps.setDouble(4, impuestos);
                ps.setDouble(5, total);
                ps.setString(6, usuario);
                ps.setString(7, estado);
                ps.executeUpdate();
                ResultSet rs = ps.getGeneratedKeys();
                rs.next();
                long id = rs.getLong(1);
                conn.commit();
                return id;
            } catch (Exception e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    public void insertarVentaItem(long ventaId, long productoId, Long tamanioId, Long saborId, int cantidad, double precioUnit, double descuento) throws Exception {
        try (Connection conn = Db.get();
             PreparedStatement ps = conn.prepareStatement(
                     "INSERT INTO venta_item(venta_id, producto_id, tamanio_id, sabor_id, cantidad, precio_unitario, descuento) VALUES(?,?,?,?,?,?,?)")) {
            ps.setLong(1, ventaId);
            ps.setLong(2, productoId);
            if (tamanioId == null) ps.setNull(3, Types.INTEGER); else ps.setLong(3, tamanioId);
            if (saborId == null) ps.setNull(4, Types.INTEGER); else ps.setLong(4, saborId);
            ps.setInt(5, cantidad);
            ps.setDouble(6, precioUnit);
            ps.setDouble(7, descuento);
            ps.executeUpdate();
        }
    }
}
