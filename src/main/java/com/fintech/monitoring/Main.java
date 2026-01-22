package com.fintech.monitoring;

import com.fintech.monitoring.Gui.LoginWindow;
import com.fintech.monitoring.Network.TransactionGenerator;

public class Main {
    // Replace with your actual MongoDB connection string
    private static final String MONGO_URI = "mongodb+srv://12b23sooryachandirang_db_user:pxAsbmdUr7yACOST@banking.crc6nyy.mongodb.net/?retryWrites=true&w=majority&appName=Banking";

    public static void main(String[] args) {
        // Start the transaction generator thread in the background
        new Thread(new TransactionGenerator(MONGO_URI)).start();

        // Launch the login window
        javax.swing.SwingUtilities.invokeLater(() -> {
            LoginWindow loginWindow = new LoginWindow(MONGO_URI);
            loginWindow.setVisible(true);
        });
    }
}
