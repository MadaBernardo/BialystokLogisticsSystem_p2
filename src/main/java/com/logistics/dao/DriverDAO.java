package com.logistics.dao;

import com.logistics.database.DatabaseManager;
import com.logistics.model.Driver;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DriverDAO {

    public void insert(Driver driver) {
        // Using 'vehicle' to stay consistent with your request
        String sql = "INSERT INTO drivers (name, vehicle) VALUES (?, ?)";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, driver.getName());
            pstmt.setString(2, driver.getVehicle());

            pstmt.executeUpdate();
            System.out.println("LOG: Driver saved successfully to SQLite.");

        } catch (SQLException e) {
            System.err.println("DAO ERROR (Insert): " + e.getMessage());
        }
    }

    public List<Driver> selectAll() {
        List<Driver> list = new ArrayList<>();
        String sql = "SELECT * FROM drivers";

        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                // CRITICAL FIX: We now retrieve the ID from the database
                Driver d = new Driver(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("vehicle")
                );
                list.add(d);
            }
        } catch (SQLException e) {
            System.err.println("DAO ERROR (Select): " + e.getMessage());
        }
        return list;
    }

    public void delete(int id) {
        String sql = "DELETE FROM drivers WHERE id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println("LOG: Driver ID " + id + " deleted.");

        } catch (SQLException e) {
            System.err.println("DAO ERROR (Delete): " + e.getMessage());
        }
    }
}