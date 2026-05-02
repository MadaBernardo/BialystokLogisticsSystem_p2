package com.logistics.controller;

import com.logistics.model.Delivery;
import com.logistics.model.Driver;
import com.logistics.dao.DeliveryDAO;
import com.logistics.dao.DriverDAO;
import com.logistics.dao.AssignmentDAO;
import java.util.List;

/**
 * The bridge between the View (TUI/GUI) and the Database.
 * No more manual ID management; SQLite handles the heavy lifting.
 */
public class LogisticsController {

    private final DeliveryDAO deliveryDao;
    private final DriverDAO driverDao;
    private final AssignmentDAO assignmentDao;

    public LogisticsController() {
        // Initialize the DAOs to handle SQLite operations
        this.deliveryDao = new DeliveryDAO();
        this.driverDao = new DriverDAO();
        this.assignmentDao = new AssignmentDAO();
    }

    // --- DELIVERY OPERATIONS ---

    public void addDelivery(String address, double weight) {
        // ID is 0 because SQLite generates it automatically
        Delivery d = new Delivery(address, weight);
        deliveryDao.insert(d);
    }

    public List<Delivery> getAllDeliveries() {
        return deliveryDao.selectAll();
    }

    public void removeDeliveryById(int id) {
        deliveryDao.delete(id);
    }

    public void toggleDeliveryStatus(int id, boolean currentStatus) {
        // Inverts the status and updates the database
        deliveryDao.updateStatus(id, !currentStatus);
    }

    // --- DRIVER OPERATIONS ---

    public void addDriver(String name, String vehicle) {
        // Consistent with Project 1 attributes
        Driver d = new Driver(name, vehicle);
        driverDao.insert(d);
    }

    public List<Driver> getAllDrivers() {
        return driverDao.selectAll();
    }

    public void removeDriverById(int id) {
        driverDao.delete(id);
    }

    // --- ASSIGNMENT OPERATIONS ---

    /**
     * Links a delivery to a driver in the SQLite assignments table.
     */
    public void assignDelivery(int deliveryId, int driverId) {
        assignmentDao.assignDelivery(deliveryId, driverId);
    }
}