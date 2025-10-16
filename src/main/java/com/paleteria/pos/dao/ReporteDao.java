package com.paleteria.pos.dao;

import com.paleteria.pos.db.Db;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReporteDao {

    // --------- DTOs sencillos para el reporte ----------
    public static class CorteDia {
        public String fecha;   // yyyy-MM-dd
        public double total;   // total cobrado ese día
        public int tickets;    // número de ventas cobradas
    }

    public static class Linea {
        public long ventaId;
        public String producto;
        public int cantidad;
        public double importe;
    }

    // --------- Queries ----------
    public CorteDia corteDia(LocalDate fecha) throws Exception {
        String ymd = fecha.toString(); // "2025-09-29"
        String sql = """
            SELECT
              date(fecha) AS f,
              COUNT(*) AS tickets,
              COALESCE(SUM(total),0) AS total
            FROM venta
            WHERE estado='COBRADA'
              AND date(fecha) = ?
        """;
        try (Connection c = Db.get();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, ymd);
            try (ResultSet rs = ps.executeQuery()) {
                CorteDia r = new CorteDia();
                if (rs.next()) {
                    r.fecha = rs.getString("f");
                    r.tickets = rs.getInt("tickets");
                    r.total = rs.getDouble("total");
                } else {
                    r.fecha = ymd; r.tickets = 0; r.total = 0.0;
                }
                return r;
            }
        }
    }

    public List<Linea> detalleDia(LocalDate fecha) throws Exception {
        String ymd = fecha.toString();
        String sql = """
            SELECT vi.venta_id AS ventaId,
                   ('Paleta ' || s.nombre) AS producto,
                   vi.cantidad AS cantidad,
                   (vi.cantidad * vi.precio_unitario) AS importe
            FROM venta v
            JOIN venta_item vi ON vi.venta_id = v.id
            LEFT JOIN sabor s ON s.id = vi.sabor_id
            WHERE v.estado='COBRADA'
              AND date(v.fecha) = ?
            ORDER BY vi.venta_id
        """;
        try (Connection c = Db.get();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, ymd);
            try (ResultSet rs = ps.executeQuery()) {
                List<Linea> out = new ArrayList<>();
                while (rs.next()) {
                    Linea l = new Linea();
                    l.ventaId = rs.getLong("ventaId");
                    l.producto = rs.getString("producto");
                    l.cantidad = rs.getInt("cantidad");
                    l.importe = rs.getDouble("importe");
                    out.add(l);
                }
                return out;
            }
        }
    }
}
