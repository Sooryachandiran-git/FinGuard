package com.fintech.monitoring;

import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import org.bson.Document;

public class InsertTestUsers {
    public static void main(String[] args) {
        String mongoUri = "mongodb+srv://12b23sooryachandirang_db_user:pxAsbmdUr7yACOST@banking.crc6nyy.mongodb.net/?retryWrites=true&w=majority";
        try (MongoClient client = MongoClients.create(mongoUri)) {
            MongoDatabase database = client.getDatabase("fintech_monitoring");
            MongoCollection<Document> users = database.getCollection("users");

            // Manager user
            users.insertOne(new Document()
                    .append("username", "manager1")
                    .append("password", "manager123")
                    .append("role", "manager"));

            // Employee user
            users.insertOne(new Document()
                    .append("username", "employee1")
                    .append("password", "employee123")
                    .append("role", "employee"));

            System.out.println("Test users inserted!");
        }
    }
}
