package com.fintech.monitoring.Anomaly_Detection;

import org.bson.Document;
import com.mongodb.client.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class AnomalyDetector {

    private MongoDatabase database;

    public AnomalyDetector(MongoDatabase database) {
        this.database = database;
    }

    // Start analysis in a new thread
    public void startThread(List<Document> transactions) {
        Thread analysisThread = new Thread(() -> analyzeTransactions(transactions));
        analysisThread.start();
    }

    // Core analysis logic (synchronized for thread safety)
    private synchronized void analyzeTransactions(List<Document> transactions) {
        MongoCollection<Document> analysisLogCollection = database.getCollection("analysis_logs");
        MongoCollection<Document> blacklistCollection = database.getCollection("blacklist");
        MongoCollection<Document> txnCollection = database.getCollection("transactions");

        for (Document txn : transactions) {
            String transactionId = txn.getString("transaction_id");
            String user = txn.getString("user_name");
            double amount = txn.getDouble("amount");
            String timestamp = txn.getString("timestamp");
            // String location = txn.getString("location"); // Optional

            boolean isAnomalous = false;
            String reason = "";

            // Check high amount
            if (amount > 10000) {
                isAnomalous = true;
                reason += "High Amount; ";
            }

            // Check high transaction frequency
            int recentTxnCount = getTransactionCountForUserLastHour(user, txnCollection);
            if (recentTxnCount > 20) {
                isAnomalous = true;
                reason += "High Transaction Frequency; ";
            }

            // Check transaction time
            LocalTime txnTime = LocalTime.parse(timestamp.substring(11, 19), DateTimeFormatter.ISO_TIME);
            if (txnTime.isBefore(LocalTime.of(6, 0)) || txnTime.isAfter(LocalTime.of(22, 0))) {
                isAnomalous = true;
                reason += "Odd Transaction Time; ";
            }

            // Check if user is blacklisted
            Document blacklisted = blacklistCollection.find(new Document("username", user)).first();
            if (blacklisted != null) {
                isAnomalous = true;
                reason += "User is Blacklisted; ";
            }

            // Insert anomaly log
            Document analysisLog = new Document("transaction_id", transactionId)
                    .append("user_name", user)
                    .append("timestamp", timestamp)
                    .append("amount", amount)
                    //.append("location", location)
                    .append("is_anomalous", isAnomalous)
                    .append("reason", reason.trim());

            analysisLogCollection.insertOne(analysisLog);
        }
    }

    // Actual DB query to get transaction count in last hour
    private int getTransactionCountForUserLastHour(String user, MongoCollection<Document> txnCollection) {
        long oneHourAgo = System.currentTimeMillis() - 3600_000; // 1 hour in ms
        return (int) txnCollection.countDocuments(
                new Document("user_name", user)
                        .append("timestamp", new Document("$gte", String.valueOf(oneHourAgo)))
        );
    }
}
