# High-Throughput Fan-Out Engine (Java Backend Engineering Challenge)

## Overview
This project simulates a Distributed Data Fan-Out & Transformation Engine.
It reads records from a flat file, transforms them, and dispatches them
concurrently to multiple sinks.

## Architecture

### 1. Ingestion Layer (Producer)
- Streams records line-by-line using BufferedReader.
- Ensures memory efficiency (no full file loading).

### 2. Transformation Layer (Strategy Concept)
- Transformer class modifies records before distribution.
- Demonstrates extensible transformation logic.

### 3. Distribution Layer (Fan-Out Engine)
Implemented using Strategy Pattern:
- REST Sink
- gRPC Sink
- Message Queue Sink
- Wide Column DB Sink

### 4. Concurrency
- ExecutorService with fixed thread pool.
- Each sink runs in parallel to simulate high-throughput processing.

## Design Decisions
- Streaming approach avoids OOM issues.
- Sink interface allows easy extensibility.
- Thread pool ensures scalable fan-out.

## How to Run

Compile:
javac src/sinks/*.java src/transform/*.java src/producer/*.java src/orchestrator/*.java src/Main.java

Run:
java -cp src Main

## Assumptions
- External systems (REST, MQ, DB) are simulated for demonstration.

## Prompts Used
GPT-assisted design and implementation as allowed in assignment instructions.
