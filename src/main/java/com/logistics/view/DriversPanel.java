package com.logistics.view;

import com.logistics.controller.LogisticsController;
import com.logistics.model.Driver;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Panel for managing the driver fleet.
 * Updated to use the 'vehicle' attribute for consistency with Project 1.
 */
public class DriversPanel extends JPanel {

    private final LogisticsController controller;
    private JTable driverTable;
    private DefaultTableModel tableModel;

    private JTextField nameField;
    private JTextField vehicleField; // Renamed from licenseField

    public DriversPanel(LogisticsController controller) {
        this.controller = controller;
        setLayout(new BorderLayout(10, 10));

        setupTable();
        setupForm();
        refreshTableData();
    }

    private void setupTable() {
        String[] columns = {"ID", "Name", "Vehicle"}; // Updated column header
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };

        driverTable = new JTable(tableModel);
        add(new JScrollPane(driverTable), BorderLayout.CENTER);
    }

    private void setupForm() {
        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        nameField = new JTextField(15);
        vehicleField = new JTextField(10);
        JButton addButton = new JButton("Register Driver");
        JButton deleteButton = new JButton("Remove Selected");

        deleteButton.setBackground(new Color(220, 53, 69));
        deleteButton.setForeground(Color.WHITE);

        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Vehicle:"));
        formPanel.add(vehicleField);
        formPanel.add(addButton);
        formPanel.add(deleteButton);

        addButton.addActionListener(e -> handleAddDriver());
        deleteButton.addActionListener(e -> handleDeleteDriver());

        add(formPanel, BorderLayout.SOUTH);
    }

    private void handleAddDriver() {
        String name = nameField.getText().trim();
        String vehicle = vehicleField.getText().trim();

        if (name.isEmpty() || vehicle.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        controller.addDriver(name, vehicle); // Correctly using vehicle
        nameField.setText("");
        vehicleField.setText("");
        refreshTableData();
    }

    private void handleDeleteDriver() {
        int row = driverTable.getSelectedRow();
        if (row != -1) {
            int id = (int) tableModel.getValueAt(row, 0);
            // CRITICAL FIX: Changed from removeDeliveryById to removeDriverById
            controller.removeDriverById(id);
            refreshTableData();
        } else {
            JOptionPane.showMessageDialog(this, "Select a driver first.");
        }
    }

    public void refreshTableData() {
        tableModel.setRowCount(0);
        List<Driver> drivers = controller.getAllDrivers();
        for (Driver d : drivers) {
            // Using d.getVehicle() for consistency
            Object[] row = { d.getId(), d.getName(), d.getVehicle() };
            tableModel.addRow(row);
        }
    }
}