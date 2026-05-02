package com.logistics.view;

import com.logistics.controller.LogisticsController;
import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.*;

public class MainGuiView extends JFrame {

    private JTabbedPane tabbedPane;
    private final LogisticsController controller;

    public MainGuiView(LogisticsController controller) {
        this.controller = controller;

        setTitle("Białystok Logistics System - Management Console");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        // TOP PANEL: Navigation
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        topPanel.setBackground(new Color(240, 240, 240));

        JButton switchButton = new JButton("Switch to Text Mode (TUI)");
        JButton exitButton = new JButton("Quit System");

        exitButton.setBackground(new Color(180, 0, 0));
        exitButton.setForeground(Color.WHITE);

        // Action to switch to TUI using a separate Thread (Fix for the freeze error)
        switchButton.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Switch to Terminal Mode?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                this.dispose();
                new Thread(() -> {
                    try {
                        TuiView tui = new TuiView();
                        tui.start();
                        tui.interactionLoop(controller);
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }).start();
            }
        });

        exitButton.addActionListener(e -> System.exit(0));

        topPanel.add(switchButton);
        topPanel.add(exitButton);
        add(topPanel, BorderLayout.NORTH);

        // CENTER PANEL: Tabs
        tabbedPane = new JTabbedPane();

        DeliveriesPanel deliveriesPanel = new DeliveriesPanel(controller);
        DriversPanel driversPanel = new DriversPanel(controller);
        AssignmentsPanel assignmentsPanel = new AssignmentsPanel(controller);

        tabbedPane.addTab("Deliveries", deliveriesPanel);
        tabbedPane.addTab("Drivers", driversPanel);
        tabbedPane.addTab("Assignments", assignmentsPanel);

        // Auto-refresh when changing tabs
        tabbedPane.addChangeListener(e -> {
            Component selected = tabbedPane.getSelectedComponent();
            if (selected instanceof DeliveriesPanel) ((DeliveriesPanel) selected).refreshTableData();
            else if (selected instanceof DriversPanel) ((DriversPanel) selected).refreshTableData();
            else if (selected instanceof AssignmentsPanel) ((AssignmentsPanel) selected).refreshLists();
        });

        add(tabbedPane, BorderLayout.CENTER);

        // BOTTOM PANEL: Status Bar
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusPanel.setBorder(BorderFactory.createEtchedBorder());
        statusPanel.add(new JLabel(" System Connected to SQLite | Mode: Graphical"));
        add(statusPanel, BorderLayout.SOUTH);
    }
}