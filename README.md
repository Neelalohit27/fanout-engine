# High-Throughput Fan-Out Engine
## 🎯 Project Overview

The Fan-Out Engine is a high-throughput concurrent processing system designed to:

💠Ingest structured data from a file

💠Distribute each record to multiple sinks

💠Process records in parallel

💠Apply rate limiting per sink

💠Retry on failures with backoff

💠Enforce backpressure using a bounded queue

💠Track processing metrics

💠This project demonstrates real-world distributed system concepts such as concurrency, resilience, and observability.

## 🏗 Architecture Highlights

1. Producer–Consumer Model

2. Bounded BlockingQueue → Backpressure control

3. Multiple Worker Threads → Parallel processing

4. Fan-Out Pattern → One record → Multiple sinks

5. Retry Mechanism (3 attempts) with backoff

6. Rate Limiting per Sink

7. Live Metrics Reporting

8. YAML-Based Configuration

## 🛠 Technologies Used

Java 24

Maven

SnakeYAML (Configuration loading)

SLF4J (Logging)

Java Concurrency (BlockingQueue, Virtual Threads)

## 📂 Project Structure
```bash
src/main/java/com/lohit
 ├── app
 ├── config
 ├── ingestion
 ├── metrics
 ├── model
 ├── orchestrator
 ├── sink
 ├── throttling
 └── transformer
src/main/resources
 └── application.yaml
```

## ▶ How to Run the Project
### ✅ Prerequisites

Java 24 installed

Maven installed

Check versions:

java -version
mvn -version

🟢 Step 1: Navigate to Project Root
```bash
cd fanout-engine
```
🟢 Step 2: Build the Project
```bash
mvn clean compile
```
🟢 Step 3: Run the Application
```bash
mvn exec:java
```
## 📊 Expected Output

Records processed by multiple sinks

Parallel, non-deterministic execution order

Retry logs on simulated failures

Periodic metrics summary:

---- **METRICS** ----
Processed: XX
Failed: X
-----------------

## 🧠 Key Design Concepts Demonstrated

Backpressure handling using bounded queues

Concurrent worker execution

Failure isolation between sinks

Rate-limited downstream systems

Metrics-driven observability

Configurable system behavior via YAML

## 🏁 Conclusion

This project showcases a scalable, resilient fan-out processing architecture suitable for high-throughput distributed systems. It reflects core backend engineering principles such as concurrency control, fault tolerance, and system observability.