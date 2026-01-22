package com.fintech.monitoring.Anomaly_Detection;

import org.bson.Document;

public class HighAmountRule implements AnomalyRule {
    @Override
    public boolean isAnomalous(Document txn) {
        // Check if amount is greater than 10000
        return txn.getDouble("amount") > 10000;
    }

    @Override
    public String getReason() {
        return "High Amount";
    }
}
