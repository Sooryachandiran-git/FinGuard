package com.fintech.monitoring.Anomaly_Detection;

import org.bson.Document;

public interface AnomalyRule {
    boolean isAnomalous(Document transaction);

    String getReason();
}
