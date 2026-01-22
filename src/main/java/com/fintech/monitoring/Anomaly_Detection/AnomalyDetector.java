package com.fintech.monitoring.Anomaly_Detection;

import org.bson.Document;
import com.mongodb.client.*;
import java.util.ArrayList;
import java.util.List;

public class AnomalyDetector {

    private MongoDatabase database;
    private List<AnomalyRule> rules;
    // The Queue acts as a buffer between the Simulator and the Detector
    private java.util.concurrent.BlockingQueue<Document> transactionQueue;

    public AnomalyDetector(MongoDatabase database) {
        this.database = database;
        this.rules = new ArrayList<>();
        // Capacity of 1000. If queue is full, the generator will wait.
        // This provides "Backpressure" handling automatically.
        this.transactionQueue = new java.util.concurrent.LinkedBlockingQueue<>(1000);

        initializeRules();

        // Start the single consumer thread immediately
        startConsumerThread();
    }

    private void initializeRules() {
        rules.add(new HighAmountRule());
        rules.add(new OddTimeRule());
        rules.add(new BlacklistRule(database.getCollection("blacklist")));
        rules.add(new HighFrequencyRule(database.getCollection("transactions")));
    }

    // PRODUCER METHOD: Called by TransactionGenerator
    public void addTransaction(Document transaction) {
        try {
            transactionQueue.put(transaction); // Puts into queue, waits if full
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();
        }
    }

    // CONSUMER THREAD: Runs forever, processing items 1-by-1
    private void startConsumerThread() {
        Thread consumerThread = new Thread(() -> {
            MongoCollection<Document> analysisLogCollection = database.getCollection("analysis_logs");

            while (!Thread.currentThread().isInterrupted()) {
                try {
                    // .take() BLOCKS here if queue is empty. Efficient CPU usage.
                    Document txn = transactionQueue.take();
                    analyzeSingleTransaction(txn, analysisLogCollection);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                } catch (Exception e) {
                    e.printStackTrace(); // Prevent crash on single record error
                }
            }
        });

        consumerThread.setName("Anomaly-Detector-Thread");
        consumerThread.start();
    }

    // Core analysis logic
    private void analyzeSingleTransaction(Document txn, MongoCollection<Document> analysisLogCollection) {
        String transactionId = txn.getString("transaction_id");
        String user = txn.getString("user_name");
        double amount = txn.getDouble("amount");
        String timestamp = txn.getString("timestamp");

        boolean isAnomalous = false;
        StringBuilder reasonBuilder = new StringBuilder();

        // Iterate through all rules (Strategy Pattern)
        for (AnomalyRule rule : rules) {
            if (rule.isAnomalous(txn)) {
                isAnomalous = true;
                reasonBuilder.append(rule.getReason()).append("; ");
            }
        }

        // Only log if anomalous? Or log everything?
        // Following original logic: we insert an analysis log for every transaction to
        // show status.
        Document analysisLog = new Document("transaction_id", transactionId)
                .append("user_name", user)
                .append("timestamp", timestamp)
                .append("amount", amount)
                .append("is_anomalous", isAnomalous)
                .append("reason", reasonBuilder.toString().trim());

        analysisLogCollection.insertOne(analysisLog);

        if (isAnomalous) {
            System.out.println("⚠️ ANOMALY DETECTED: " + transactionId + " Reason: " + reasonBuilder);
        }
    }
}
