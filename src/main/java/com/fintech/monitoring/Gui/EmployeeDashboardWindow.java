package com.fintech.monitoring.Gui;

import com.fintech.monitoring.Data_Base.DatabaseManager;
import com.fintech.monitoring.Model.UserModel;
import org.bson.Document;
import com.mongodb.client.MongoCollection;

import javax.swing.*;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeeDashboardWindow extends JFrame {

    private JTextArea logArea;
    private DatabaseManager dbManager;

    public EmployeeDashboardWindow(UserModel user, String mongoConnectionString) {

        dbManager = new DatabaseManager(mongoConnectionString);

        setTitle("Employee Dashboard");
        setSize(600, 500);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel welcomeLabel = new JLabel("Welcome Employee: " + user.getUserName());
        welcomeLabel.setBounds(20, 20, 300, 25);
        add(welcomeLabel);

        logArea = new JTextArea();
        logArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(logArea);
        scrollPane.setBounds(20, 60, 540, 350);
        add(scrollPane);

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
}
