package com.los.config;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Enterprise Database Configuration & Raw JDBC Connection Factory.
 * Manages PostgreSQL connections (specifically tuned for Supabase Session Pooler).
 */
// [Hinglish] Ye configuration aur factory class PostgreSQL database connections ko manage karti hai aur classpath par maujood schema.sql se initial tables initialize karne ki suvidha deti hai.
public class DatabaseConfig {

    static {
        try {
            Class.forName("org.postgresql.Driver");
            DriverManager.setLoginTimeout(3);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("PostgreSQL JDBC Driver not found on classpath!", e);
        }
    }

    // [Hinglish] Ye private constructor is utility/factory class ka object bahar se banne se rokta hai.
    private DatabaseConfig() {
        // Utility / factory class
    }

    /**
     * Obtains a new standard JDBC Connection using configured credentials.
     * Strictly uses DBConnection factory with environment variable precedence.
     *
     * @return active java.sql.Connection
     * @throws SQLException if a connection cannot be established
     */
    // [Hinglish] Ye method DBConnection factory ko call karke configured credentials ke saath ek naya active JDBC Connection return karta hai.
    public static Connection getConnection() throws SQLException {
        return DBConnection.getConnection();
    }

    /**
     * Tests the database connectivity.
     * Strictly verifies live PostgreSQL JDBC connectivity without silent fallbacks.
     *
     * @return true if connection succeeded, false otherwise.
     */
    // [Hinglish] Ye method DBConnection.verifyConnection() ke zariye live PostgreSQL database connectivity test karta hai aur result (true/false) return karta hai.
    public static boolean testConnection() {
        try {
            return DBConnection.verifyConnection();
        } catch (SQLException e) {
            System.err.println("[DatabaseConfig] PostgreSQL JDBC connection test failed: " + e.getMessage());
            return false;
        }
    }

    /**
     * Executes the initial schema.sql if the database tables need to be created.
     */
    // [Hinglish] Ye method classpath se schema.sql file read karta hai, '--' comment lines skip karke SQL statements ko ';' par split karta hai aur database mein execute karta hai.
    public static void initializeDatabase() throws SQLException {
        InputStream is = DatabaseConfig.class.getClassLoader().getResourceAsStream("schema.sql");
        if (is == null) {
            is = Thread.currentThread().getContextClassLoader().getResourceAsStream("schema.sql");
        }
        if (is == null) {
            System.err.println("[DatabaseConfig] schema.sql not found on classpath. Skipping auto-init.");
            return;
        }

        StringBuilder sb = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Ignore comment lines
                if (line.trim().startsWith("--")) {
                    continue;
                }
                sb.append(line).append("\n");
            }
        } catch (Exception e) {
            throw new SQLException("Failed to read schema.sql from resources", e);
        }

        String fullSql = sb.toString();
        // Split on semicolon followed by newline/whitespace to execute distinct statements
        String[] statements = fullSql.split(";\\s*(\\r?\\n)+");

        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            for (String sql : statements) {
                String trimmed = sql.trim();
                if (!trimmed.isEmpty()) {
                    stmt.execute(trimmed);
                }
            }
        }
    }
}
