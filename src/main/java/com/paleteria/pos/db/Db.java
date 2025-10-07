
package com.paleteria.pos.db;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.stream.Collectors;

public class Db {
    private static final String URL = "jdbc:sqlite:pos.db";

    public static Connection get() throws SQLException {
        Connection c = DriverManager.getConnection(URL);
        try (Statement st = c.createStatement()) {
            st.execute("PRAGMA foreign_keys = ON");
        } catch (Exception ignored) {}
        return c;
    }

    public static void init() {
        try (Connection c = get()) {
            execSqlResource(c, "/schema.sql");
            execSqlResource(c, "/seed.sql");
        } catch (Exception e) {
            throw new RuntimeException("Error inicializando BD: " + e.getMessage(), e);
        }
    }

    private static void execSqlResource(Connection c, String resPath) throws Exception {
        InputStream in = Db.class.getResourceAsStream(resPath);
        if (in == null) return;
        String sql = new BufferedReader(new InputStreamReader(in))
                .lines().collect(Collectors.joining("\n"));
        for (String stmt : sql.split(";")) {
            String s = stmt.trim();
            if (s.isEmpty()) continue;
            try (Statement st = c.createStatement()) { st.execute(s); }
        }
    }
}
