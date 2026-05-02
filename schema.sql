-- schema.sql

-- Table for delivery tasks
CREATE TABLE IF NOT EXISTS deliveries (
                                          id INTEGER PRIMARY KEY AUTOINCREMENT,
                                          address TEXT NOT NULL,
                                          weight REAL NOT NULL,
                                          status TEXT DEFAULT 'PENDING' -- Matches 'DONE' or 'PENDING' in the DAO
);

-- Table for drivers (estafetas)
CREATE TABLE IF NOT EXISTS drivers (
                                       id INTEGER PRIMARY KEY AUTOINCREMENT,
                                       name TEXT NOT NULL,
                                       vehicle TEXT NOT NULL -- Changed from license_plate to vehicle for consistency
);

-- Junction table for Assignment (Association)
-- Relates one driver to one or more deliveries
CREATE TABLE IF NOT EXISTS assignments (
                                           delivery_id INTEGER UNIQUE, -- Each delivery is assigned to only one driver
                                           driver_id INTEGER,
                                           assigned_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                           FOREIGN KEY (delivery_id) REFERENCES deliveries(id) ON DELETE CASCADE,
                                           FOREIGN KEY (driver_id) REFERENCES drivers(id) ON DELETE CASCADE
);