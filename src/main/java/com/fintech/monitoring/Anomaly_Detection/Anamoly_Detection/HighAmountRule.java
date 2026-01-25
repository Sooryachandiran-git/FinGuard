package com.fintech.monitoring.Anamoly_Detection;

import org.bson.Document;

public class HighAmountRule implements AnomalyRule {
    @Override
    public boolean isAnomalous(Document txn) {
        return txn.getDouble("amount") > 10000;
    }

    @Override
    public String getReason() {
        return "High Amount";
    }
}
