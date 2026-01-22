package com.fintech.monitoring.Model;

import org.bson.Document;

public class Anomaly {
    private String transactionId;
    private String user;
    private double amount;
    private long timestamp;
    private String reason;

    public Anomaly(String transactionId, String user, double amount, long timestamp, String reason) {
        this.transactionId = transactionId;
        this.user = user;
        this.amount = amount;
        this.timestamp = timestamp;
        this.reason = reason;
    }

    public String getTransactionId() { return transactionId; }
    public String getUser() { return user; }
    public double getAmount() { return amount; }
    public long getTimestamp() { return timestamp; }
    public String getReason() { return reason; }

    // Convert to BSON Document
    public Document toDocument() {
        return new Document("Transaction_id", transactionId)
                .append("user", user)
                .append("amount", amount)
                .append("timestamp", timestamp)
                .append("reason", reason);
    }

    @Override
    public String toString() {
        return "Anomaly{" +
                "transactionId='" + transactionId + '\'' +
                ", user='" + user + '\'' +
                ", amount=" + amount +
                ", timestamp=" + timestamp +
                ", reason='" + reason + '\'' +
                '}';
    }
}
