package com.logistics.dao;

import com.logistics.database.DatabaseManager;
import com.logistics.model.Delivery;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DeliveryDAO {

    public void insert(Delivery delivery) {
        String sql = "INSERT INTO deliveries (address, weight, status) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, delivery.getDestinationAddress());
            pstmt.setDouble(2, delivery.getWeight());
            pstmt.setString(3, delivery.isDelivered() ? "DONE" : "PENDING");

            pstmt.executeUpdate();
            System.out.println("LOG: Delivery saved to SQLite.");

        } catch (SQLException e) {
            System.err.println("DAO ERROR (Insert Delivery): " + e.getMessage());
        }
    }

    public List<Delivery> selectAll() {
        List<Delivery> list = new ArrayList<>();
        String sql = "SELECT * FROM deliveries";

        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                // Mapping: We check if the text in DB is "DONE" to set boolean to true
                boolean isDone = "DONE".equals(rs.getString("status"));

                Delivery d = new Delivery(
                        rs.getInt("id"),
                        rs.getString("address"),
                        rs.getDouble("weight"),
                        isDone
                );
                list.add(d);
            }
        } catch (SQLException e) {
            System.err.println("DAO ERROR (Select All Deliveries): " + e.getMessage());
        }
        return list;
    }

    public void delete(int id) {
        String sql = "DELETE FROM deliveries WHERE id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("DAO ERROR (Delete Delivery): " + e.getMessage());
        }
    }

    public void updateStatus(int id, boolean isDelivered) {
        String sql = "UPDATE deliveries SET status = ? WHERE id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, isDelivered ? "DONE" : "PENDING");
            pstmt.setInt(2, id);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("DAO ERROR (Update Status): " + e.getMessage());
        }
    }
}