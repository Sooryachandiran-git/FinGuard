package com.fintech.monitoring.Anomaly_Detection;

import org.bson.Document;
import com.mongodb.client.*;
import java.util.ArrayList;
import java.util.List;

public class AnomalyDetector {

    private MongoDatabase database;
    private List<AnomalyRule> rules;

    public AnomalyDetector(MongoDatabase database) {
        this.database = database;
        this.rules = new ArrayList<>();
        initializeRules();
    }

    private void initializeRules() {
        rules.add(new HighAmountRule());
        rules.add(new OddTimeRule());
        rules.add(new BlacklistRule(database.getCollection("blacklist")));
        rules.add(new HighFrequencyRule(database.getCollection("transactions")));
    }

    // Start analysis in a new thread
    public void startThread(List<Document> transactions) {
        Thread analysisThread = new Thread(() -> analyzeTransactions(transactions));
        analysisThread.start();
    }

    // Core analysis logic (synchronized for thread safety)
    private synchronized void analyzeTransactions(List<Document> transactions) {
        MongoCollection<Document> analysisLogCollection = database.getCollection("analysis_logs");

        for (Document txn : transactions) {
            String transactionId = txn.getString("transaction_id");
            String user = txn.getString("user_name");
            double amount = txn.getDouble("amount");
            String timestamp = txn.getString("timestamp");
            // String location = txn.getString("location"); // Optional

            boolean isAnomalous = false;
            StringBuilder reasonBuilder = new StringBuilder();

            // Iterate through all rules (Strategy Pattern)
            for (AnomalyRule rule : rules) {
                if (rule.isAnomalous(txn)) {
                    isAnomalous = true;
                    reasonBuilder.append(rule.getReason()).append("; ");
                }
            }

            // Insert anomaly log
            Document analysisLog = new Document("transaction_id", transactionId)
                    .append("user_name", user)
                    .append("timestamp", timestamp)
                    .append("amount", amount)
                    // .append("location", location)
                    .append("is_anomalous", isAnomalous)
                    .append("reason", reasonBuilder.toString().trim());

            analysisLogCollection.insertOne(analysisLog);
        }
    }
}
