package com.logistics.view;

import com.logistics.controller.LogisticsController;
import com.logistics.model.Delivery;
import com.logistics.model.Driver;
import javax.swing.*;
import java.awt.*;

/**
 * Manages the connection between a Delivery and a Driver.
 */
public class AssignmentsPanel extends JPanel {

    private final LogisticsController controller;
    private DefaultListModel<String> deliveryListModel;
    private DefaultListModel<String> driverListModel;
    private JList<String> deliveryList;
    private JList<String> driverList;

    public AssignmentsPanel(LogisticsController controller) {
        this.controller = controller;
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initComponents();
        refreshLists();
    }

    private void initComponents() {
        JPanel listsPanel = new JPanel(new GridLayout(1, 2, 20, 0));

        deliveryListModel = new DefaultListModel<>();
        deliveryList = new JList<>(deliveryListModel);
        listsPanel.add(createTitledList("Select Pending Delivery", deliveryList));

        driverListModel = new DefaultListModel<>();
        driverList = new JList<>(driverListModel);
        listsPanel.add(createTitledList("Select Available Driver", driverList));

        add(listsPanel, BorderLayout.CENTER);

        JButton assignButton = new JButton("Confirm Assignment");
        assignButton.setFont(new Font("Arial", Font.BOLD, 14));
        assignButton.setPreferredSize(new Dimension(0, 40));

        assignButton.addActionListener(e -> handleAssignment());
        add(assignButton, BorderLayout.SOUTH);
    }

    private JScrollPane createTitledList(String title, JList<String> list) {
        JScrollPane scroll = new JScrollPane(list);
        scroll.setBorder(BorderFactory.createTitledBorder(title));
        return scroll;
    }

    private void handleAssignment() {
        String delStr = deliveryList.getSelectedValue();
        String driStr = driverList.getSelectedValue();

        if (delStr == null || driStr == null) {
            JOptionPane.showMessageDialog(this, "Select one item from each list!");
            return;
        }

        try {
            // Extract IDs (assuming format "ID - Name")
            int delId = Integer.parseInt(delStr.split(" - ")[0]);
            int driId = Integer.parseInt(driStr.split(" - ")[0]);

            controller.assignDelivery(delId, driId);
            JOptionPane.showMessageDialog(this, "Delivery successfully assigned to driver.");

            // Clear selection and refresh to show any status changes
            deliveryList.clearSelection();
            driverList.clearSelection();
            refreshLists();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error during assignment: " + ex.getMessage());
        }
    }

    public void refreshLists() {
        deliveryListModel.clear();
        driverListModel.clear();

        for (Delivery d : controller.getAllDeliveries()) {
            // We only list pending deliveries to make it cleaner
            if (!d.isDelivered()) {
                deliveryListModel.addElement(d.getId() + " - " + d.getDestinationAddress());
            }
        }

        for (Driver dr : controller.getAllDrivers()) {
            driverListModel.addElement(dr.getId() + " - " + dr.getName() + " (" + dr.getVehicle() + ")");
        }
    }
}