
package com.paleteria.pos.dao;

import com.paleteria.pos.db.Db;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class InventarioDao {
    public void restar(long ingredienteId, double cantidad) throws Exception {
        try (Connection conn = Db.get();
             PreparedStatement ps = conn.prepareStatement("UPDATE inventario SET cantidad = cantidad - ? WHERE ingrediente_id = ?")) {
            ps.setDouble(1, cantidad);
            ps.setLong(2, ingredienteId);
            ps.executeUpdate();
        }
    }

    public void logMovimiento(long ingredienteId, double delta, String motivo, String ref) throws Exception {
        try (Connection conn = Db.get();
             PreparedStatement ps = conn.prepareStatement(
                     "INSERT INTO mov_inventario(fecha, ingrediente_id, delta, motivo, ref) VALUES(datetime('now'),?,?,?,?)")) {
            ps.setLong(1, ingredienteId);
            ps.setDouble(2, delta);
            ps.setString(3, motivo);
            ps.setString(4, ref);
            ps.executeUpdate();
        }
    }

}
