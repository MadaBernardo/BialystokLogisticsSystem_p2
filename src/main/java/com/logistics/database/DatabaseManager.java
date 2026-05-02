package com.logistics.database;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * DatabaseManager handles the lifecycle of the SQLite database.
 * It provides connections and initializes the schema from an external SQL file.
 */
public class DatabaseManager {

    // Database connection URL (creates 'logistics.db' in the project root)
    private static final String URL = "jdbc:sqlite:logistics.db";

    // Path to the SQL file containing the table definitions
    private static final String SCHEMA_PATH = "schema.sql";

    /**
     * Establishes a new connection to the SQLite database.
     * @return Connection object to interact with the database.
     * @throws SQLException if the connection fails.
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    /**
     * Reads the schema.sql file and executes its commands to set up the database.
     * This ensures the Java code and SQL definitions stay synchronized.
     */
    public static void initializeDatabase() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            // 1. Read the entire content of schema.sql into a String
            String schema = Files.readString(Paths.get(SCHEMA_PATH));

            // 2. Split the script into individual queries by semicolon
            // SQLite JDBC drivers often require executing one statement at a time.
            String[] queries = schema.split(";");

            for (String query : queries) {
                // Trim whitespace and skip empty strings (e.g., after the last semicolon)
                if (!query.trim().isEmpty()) {
                    stmt.execute(query);
                }
            }

            System.out.println("LOG: Database initialized successfully from " + SCHEMA_PATH);

        } catch (IOException e) {
            System.err.println("CRITICAL ERROR: Could not find or read " + SCHEMA_PATH);
            System.err.println("Make sure the file exists in the project root folder.");
        } catch (SQLException e) {
            System.err.println("DATABASE ERROR: Initialization failed -> " + e.getMessage());
        }
    }
}