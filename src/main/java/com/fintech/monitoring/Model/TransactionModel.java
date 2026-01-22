package com.fintech.monitoring.Model;

import org.bson.Document;

public class TransactionModel {

    private String transactionId;
    private String user;
    private double amount;

    public TransactionModel(String transactionId, String user, double amount) {
        this.transactionId = transactionId;
        this.user = user;
        this.amount = amount;
    }

    public String getTransactionId() { return transactionId; }
    public String getUser() { return user; }
    public double getAmount() { return amount; }

    // Convert to BSON for MongoDB insertion
    public Document toDocument() {
        return new Document("Transaction_id", transactionId)
                .append("user_name", user)
                .append("amount", amount)
                .append("time_stamp", System.currentTimeMillis()); // optional timestamp
    }

    @Override
    public String toString() {
        return "TransactionModel{" +
                "transactionId='" + transactionId + '\'' +
                ", user='" + user + '\'' +
                ", amount=" + amount +
                '}';
    }
}
