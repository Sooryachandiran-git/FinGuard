package com.fintech.monitoring.Anomaly_Detection;

import com.mongodb.client.MongoCollection;
import org.bson.Document;

public class HighFrequencyRule implements AnomalyRule {
    private MongoCollection<Document> txnCollection;

    public HighFrequencyRule(MongoCollection<Document> txnCollection) {
        this.txnCollection = txnCollection;
    }

    @Override
    public boolean isAnomalous(Document txn) {
        String user = txn.getString("user_name");
        long oneHourAgo = System.currentTimeMillis() - 3600_000; // 1 hour in ms

        // This count includes the current transaction if it was already inserted,
        // or just previous ones. The logic matches the original check.
        int recentTxnCount = (int) txnCollection.countDocuments(
                new Document("user_name", user)
                        .append("timestamp", new Document("$gte", String.valueOf(oneHourAgo))));

        return recentTxnCount > 20;
    }

    @Override
    public String getReason() {
        return "High Transaction Frequency";
    }
}
