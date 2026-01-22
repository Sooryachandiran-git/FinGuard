package com.fintech.monitoring.Anamoly_Detection;

import org.bson.Document;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class OddTimeRule implements AnomalyRule {
    @Override
    public boolean isAnomalous(Document txn) {
        String timestamp = txn.getString("timestamp");
        try {
            LocalTime txnTime = LocalTime.parse(timestamp.substring(11, 19), DateTimeFormatter.ISO_TIME);
            return txnTime.isBefore(LocalTime.of(6, 0)) || txnTime.isAfter(LocalTime.of(22, 0));
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public String getReason() {
        return "Odd Transaction Time";
    }
}
