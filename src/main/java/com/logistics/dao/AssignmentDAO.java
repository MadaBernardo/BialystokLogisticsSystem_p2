package com.logistics.dao;

import com.logistics.database.DatabaseManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Data Access Object for Assignments.
 * Manages the relationship between Drivers and Deliveries.
 */
public class AssignmentDAO {

    /**
     * Assigns a delivery to a specific driver.
     * @param deliveryId The ID of the delivery task.
     * @param driverId The ID of the driver responsible.
     */
    public void assignDelivery(int deliveryId, int driverId) {
        // We use INSERT OR REPLACE to update the assignment if it already exists
        String sql = "INSERT OR REPLACE INTO assignments (delivery_id, driver_id) VALUES (?, ?)";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, deliveryId);
            pstmt.setInt(2, driverId);

            pstmt.executeUpdate();
            System.out.println("LOG: Delivery #" + deliveryId + " assigned to Driver #" + driverId);

        } catch (SQLException e) {
            System.err.println("DAO ERROR: Assignment failed -> " + e.getMessage());
        }
    }
}