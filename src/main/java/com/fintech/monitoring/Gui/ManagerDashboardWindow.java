package com.fintech.monitoring.Gui;

import com.fintech.monitoring.Data_Base.DatabaseManager;
import com.fintech.monitoring.Model.UserModel;
import org.bson.Document;
import com.mongodb.client.MongoCollection;

import javax.swing.*;
import java.util.List;
import java.util.stream.Collectors;

public class ManagerDashboardWindow extends JFrame {

    private JTextArea logArea;
    private JButton blacklistButton;
    private DatabaseManager dbManager;
    private UserModel user;

    public ManagerDashboardWindow(UserModel user, String mongoConnectionString) {
        this.user = user;
        dbManager = new DatabaseManager(mongoConnectionString);

        setTitle("Manager Dashboard");
        setSize(600, 500);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel welcomeLabel = new JLabel("Welcome Manager: " + user.getUserName());
        welcomeLabel.setBounds(20, 20, 300, 25);
        add(welcomeLabel);

        logArea = new JTextArea();
        logArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(logArea);
        scrollPane.setBounds(20, 60, 540, 300);
        add(scrollPane);

        blacklistButton = new JButton("Blacklist User");
        blacklistButton.setBounds(200, 380, 200, 30);
        add(blacklistButton);

        blacklistButton.addActionListener(e -> handleBlacklist());

        new Thread(this::updateLogsContinuously).start();
    }

    private void updateLogsContinuously() {
        while (true) {
            try {
                MongoCollection<Document> collection = dbManager.getMongoDatabase()
                        .getCollection("analysis_logs");
                List<Document> logs = collection.find().into(new java.util.ArrayList<>());

                String logText = logs.stream()
                        .map(doc -> "TxnID: " + doc.getString("transaction_id") +
                                ", User: " + doc.getString("user_name") +
                                ", Amount: " + doc.getDouble("amount") +
                                ", Anomaly: " + doc.getBoolean("is_anomalous") +
                                ", Reason: " + doc.getString("reason"))
                        .collect(Collectors.joining("\n"));

                SwingUtilities.invokeLater(() -> logArea.setText(logText));

                Thread.sleep(5000);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void handleBlacklist() {
        String username = JOptionPane.showInputDialog(this, "Enter Username to blacklist:");
        if (username != null && !username.trim().isEmpty()) {
            if (!dbManager.isUserBlacklisted(username)) {
                dbManager.insertBlacklistedUser(username, user.getUserName());
                JOptionPane.showMessageDialog(this, "User " + username + " blacklisted successfully.");
            } else {
                JOptionPane.showMessageDialog(this, "User already in blacklist.");
            }
        }
    }
}
