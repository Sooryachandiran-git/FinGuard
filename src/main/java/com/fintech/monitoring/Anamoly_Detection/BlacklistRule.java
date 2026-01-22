package com.fintech.monitoring.Anamoly_Detection;

import com.mongodb.client.MongoCollection;
import org.bson.Document;

public class BlacklistRule implements AnomalyRule {
    private MongoCollection<Document> blacklistCollection;

    public BlacklistRule(MongoCollection<Document> blacklistCollection) {
        this.blacklistCollection = blacklistCollection;
    }

    @Override
    public boolean isAnomalous(Document txn) {
        String user = txn.getString("user_name");
        Document blacklisted = blacklistCollection.find(new Document("username", user)).first();
        return blacklisted != null;
    }

    @Override
    public String getReason() {
        return "User is Blacklisted";
    }
}
