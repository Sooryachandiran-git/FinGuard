package com.fintech.monitoring.Network;

import com.fintech.monitoring.Anomaly_Detection.AnomalyDetector;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import org.bson.Document;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.ArrayList;
import java.util.List;

public class TransactionGenerator implements Runnable {

    private String mongoUri;

    public TransactionGenerator(String mongoUri) {
        this.mongoUri = mongoUri;
    }

    @Override
    public void run() {
        try (MongoClient mongoClient = MongoClients.create(mongoUri)) {

            MongoDatabase database = mongoClient.getDatabase("fintech_monitoring");
            MongoCollection<Document> txnCollection = database.getCollection("transactions");

            AnomalyDetector detector = new AnomalyDetector(database);

            Random random = new Random();
            int counter = 1;

            while (true) {
                // Generate transaction
                Document txn = new Document()
                        .append("transaction_id", "TXN" + counter++)
                        .append("user_name", "user" + (random.nextInt(5) + 1))
                        .append("amount", random.nextDouble() * 20000)
                        .append("timestamp", LocalDateTime.now().toString());

                txnCollection.insertOne(txn);
                System.out.println("Inserted transaction: " + txn.toJson());

                // Call anomaly detector
                List<Document> txnList = new ArrayList<>();
                txnList.add(txn); // analyze only the latest transaction
                detector.startThread(txnList);

                Thread.sleep(2000); // 2 seconds delay
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
