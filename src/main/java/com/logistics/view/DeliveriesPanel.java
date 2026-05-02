package com.logistics.view;

import com.logistics.controller.LogisticsController;
import com.logistics.model.Delivery;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DeliveriesPanel extends JPanel {

    private final LogisticsController controller;
    private JTable deliveryTable;
    private DefaultTableModel tableModel;
    private JTextField addressField;
    private JTextField weightField;

    public DeliveriesPanel(LogisticsController controller) {
        this.controller = controller;
        setLayout(new BorderLayout(10, 10));
        setupTable();
        setupForm();
        refreshTableData();
    }

    private void setupTable() {
        String[] columns = {"ID", "Address", "Weight (kg)", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        deliveryTable = new JTable(tableModel);
        add(new JScrollPane(deliveryTable), BorderLayout.CENTER);
    }

    private void setupForm() {
        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        addressField = new JTextField(12);
        weightField = new JTextField(5);

        JButton addButton = new JButton("Add Delivery");
        JButton toggleButton = new JButton("Toggle Status");
        JButton deleteButton = new JButton("Delete Selected");

        // Styling
        toggleButton.setBackground(new Color(0, 123, 255));
        toggleButton.setForeground(Color.WHITE);
        deleteButton.setBackground(new Color(220, 53, 69));
        deleteButton.setForeground(Color.WHITE);

        // Actions
        addButton.addActionListener(e -> handleAddDelivery());

        toggleButton.addActionListener(e -> {
            int row = deliveryTable.getSelectedRow();
            if (row != -1) {
                int id = (int) tableModel.getValueAt(row, 0);
                String status = (String) tableModel.getValueAt(row, 3);
                controller.toggleDeliveryStatus(id, status.equals("DONE"));
                refreshTableData();
            } else {
                JOptionPane.showMessageDialog(this, "Select a delivery first!");
            }
        });

        deleteButton.addActionListener(e -> handleDeleteDelivery());

        // Assembly
        formPanel.add(new JLabel("Addr:"));
        formPanel.add(addressField);
        formPanel.add(new JLabel("Kg:"));
        formPanel.add(weightField);
        formPanel.add(addButton);
        formPanel.add(new JSeparator(SwingConstants.VERTICAL));
        formPanel.add(toggleButton);
        formPanel.add(deleteButton);

        add(formPanel, BorderLayout.SOUTH);
    }

    private void handleAddDelivery() {
        try {
            String address = addressField.getText().trim();
            double weight = Double.parseDouble(weightField.getText().trim());
            if (address.isEmpty()) throw new Exception();

            controller.addDelivery(address, weight);
            addressField.setText("");
            weightField.setText("");
            refreshTableData();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Check your inputs (Address/Weight)!");
        }
    }

    private void handleDeleteDelivery() {
        int row = deliveryTable.getSelectedRow();
        if (row != -1) {
            controller.removeDeliveryById((int) tableModel.getValueAt(row, 0));
            refreshTableData();
        } else {
            JOptionPane.showMessageDialog(this, "Select row to delete.");
        }
    }

    public void refreshTableData() {
        tableModel.setRowCount(0);
        List<Delivery> deliveries = controller.getAllDeliveries();
        for (Delivery d : deliveries) {
            Object[] row = {d.getId(), d.getDestinationAddress(), d.getWeight(), d.isDelivered() ? "DONE" : "PENDING"};
            tableModel.addRow(row);
        }
    }
}