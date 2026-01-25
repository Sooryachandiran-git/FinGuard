package com.fintech.monitoring;

import com.fintech.monitoring.ui.MainDashboard;
import com.fintech.monitoring.Network.TransactionGenerator;

public class Main {
    // Replace with your actual MongoDB connection string
    private static final String MONGO_URI = "mongodb://localhost:27017";

    public static void main(String[] args) {
        // Start the transaction generator thread in the background
        new Thread(new TransactionGenerator(MONGO_URI)).start();

        // Launch the login window
        javax.swing.SwingUtilities.invokeLater(() -> {
            MainDashboard dashboard = new MainDashboard(MONGO_URI);
            dashboard.setVisible(true);
        });
    }
}
