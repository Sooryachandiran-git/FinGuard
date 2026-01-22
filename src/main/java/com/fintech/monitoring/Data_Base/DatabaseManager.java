package com.fintech.monitoring.Data_Base;

import com.mongodb.client.*;
import org.bson.Document;

public class DatabaseManager {
    private MongoClient mongoClient;
    private MongoDatabase database;

    public DatabaseManager(String connectionString) {
        mongoClient = MongoClients.create(connectionString);
        database = mongoClient.getDatabase("fintech_monitoring");
    }

    public MongoDatabase getMongoDatabase() {
        return database;
    }

    public void insertUser(Document user) {
        database.getCollection("users").insertOne(user);
    }

    public Document getUserByUsername(String username) {
        return database.getCollection("users").find(new Document("username", username)).first();
    }

    public void insertTransaction(Document txn) {
        database.getCollection("transactions").insertOne(txn);
    }

    public void insertBlacklistedUser(String username, String addedBy) {
        database.getCollection("blacklist").insertOne(new Document("username", username).append("addedBy", addedBy));
    }

    public boolean isUserBlacklisted(String username) {
        Document doc = database.getCollection("blacklist").find(new Document("username", username)).first();
        return doc != null;
    }

    public void close() {
        mongoClient.close();
    }
}
