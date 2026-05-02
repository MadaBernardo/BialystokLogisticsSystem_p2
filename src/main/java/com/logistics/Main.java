package com.logistics;

import com.logistics.database.DatabaseManager;
import com.logistics.controller.LogisticsController;
import com.logistics.view.MainGuiView;
import com.logistics.view.TuiView; // Garante que este import existe
import javax.swing.JOptionPane;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        // 1. Inicializa a Base de Dados
        DatabaseManager.initializeDatabase();

        String[] options = {"Graphical Mode (GUI)", "Text Mode (TUI)", "Exit"};

        int choice = JOptionPane.showOptionDialog(
                null,
                "Select the interface mode:",
                "Białystok Logistics System",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
        );

        switch (choice) {
            case 0:
                java.awt.EventQueue.invokeLater(() -> {
                    // Create the controller once and pass it to the GUI
                    LogisticsController controller = new LogisticsController();
                    new MainGuiView(controller).setVisible(true);
                });
                break;

            case 1:
                try {
                    System.out.println("LOG: Launching TUI...");
                    LogisticsController controller = new LogisticsController();
                    TuiView tui = new TuiView();

                    tui.start(); // Abre a janela do Lanterna
                    tui.interactionLoop(controller); // Inicia o loop de teclas

                } catch (IOException e) {
                    System.err.println("Error launching TUI: " + e.getMessage());
                }
                break;

            default:
                System.exit(0);
        }
    }
}