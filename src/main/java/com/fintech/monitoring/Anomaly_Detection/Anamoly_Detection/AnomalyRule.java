package com.fintech.monitoring.Anamoly_Detection;

import org.bson.Document;

public interface AnomalyRule {
    boolean isAnomalous(Document transaction);

    String getReason();
}
