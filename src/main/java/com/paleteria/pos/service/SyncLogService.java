
package com.paleteria.pos.service;

import com.paleteria.pos.db.Db;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class SyncLogService {
    public static class VentaMin {
        public long id; public String uuid; public double total;
        public VentaMin(long id, String uuid, double total){ this.id=id; this.uuid=uuid; this.total=total; }
    }

    public static void enqueue(String entidad, long entidadId, String operacion, String payload) throws Exception {
        try (Connection conn = Db.get();
             PreparedStatement ps = conn.prepareStatement("INSERT INTO sync_log(entidad, entidad_id, operacion, payload, fecha, enviado) VALUES(?,?,?,?,datetime('now'),0)")) {
            ps.setString(1, entidad);
            ps.setLong(2, entidadId);
            ps.setString(3, operacion);
            ps.setString(4, payload);
            ps.executeUpdate();
        }
    }
}
