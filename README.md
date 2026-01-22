# FinGuard: Real-Time Financial Anomaly Detection Engine

## Overview
FinGuard is a robust financial monitoring system designed to detect anomalous transactions in real-time. It simulates high-frequency financial transaction traffic, processes it through a pluggable anomaly detection engine, and visualizes alerts for managers and employees via a dashboard.

This project demonstrates core backend engineering concepts including **Multithreading**, **Strategy Design Pattern**, and **NoSQL Database Integration**.

## Key Features
- **High-Performance Architecture**: Implements **Producer-Consumer Pattern** using `BlockingQueue` to decouple transaction generation from analysis, ensuring thread stability under high load.
- **Real-Time Simulation**: Generates synthetic transaction streams to mimic a live financial network.
- **Smart Anomaly Detection**: Uses the **Strategy Pattern** to apply dynamic rules:
    - High-Value Transactions (> $10,000)
    - Unusual Transaction Times (Late night activity)
    - High-Frequency Bursts
    - Blacklisted User Activity
- **Role-Based Dashboards**:
    - **Manager View**: Monitor global logs, blacklist suspicious users.
    - **Employee View**: Read-only monitoring of transaction streams.
- **Persistence**: Stores all transactions and analysis logs in **MongoDB**.

## Tech Stack
- **Language**: Java 17+
- **Database**: MongoDB
- **Build Tool**: Maven
- **GUI**: Java Swing (Thread-safe implementation)
- **Concepts**: Producer-Consumer Pattern, BlockingQueue, Strategy Pattern, Multithreading, Event-Driven Architecture.

## How to Run
1. **Prerequisites**: Ensure **MongoDB** is running locally on port `27017`.
2. **Clone the Repository**:
   ```bash
   git clone https://github.com/Sooryachandiran-git/FinGuard.git
   ```
3. **Build the Project**:
   ```bash
   mvn clean install
   ```
4. **Run the Application**:
   Execute the `Main.java` class. It will verify database connections and launch the Login screen.
   *(Default test credentials can be inserted via `InsertTestUsers.java`)*

## Future Improvements
- [ ] Migrate password storage to use **BCrypt hashing**.
- [x] Implement **Producer-Consumer** queue for better load handling.
- [ ] Add **Unit Tests** (JUnit 5) for the detection rules.
- [ ] Transition dashboard to a **Web Interface** (React/Spring Boot).

---
*Developed as a high-performance backend engineering demonstration.*
