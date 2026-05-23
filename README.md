# Katalon API & Kafka Testing

## Overview

This project contains:

- REST API Testing using Katalon
- Kafka Consumer Testing
- Producer & Consumer validation

---

## Tech Stack

- Katalon Studio
- Apache Kafka
- Docker
- Groovy

---

## Features

### API Testing

- POST API Testing
- GET API Testing
- Status Code Validation
- Response Validation

### Kafka Testing

- Kafka Consumer Automation
- Topic Subscription
- Message Validation

---

## Project Structure

```bash
Test Cases/
Object Repository/
Test Suites/
Drivers/
Screenshots/
```

---

## Test Cases

- TC_API_Test
- TC_Kafka_Consumer

---

## Test Suite

- TS_Main_Test

---

## How To Run

### Start Kafka

```bash
docker compose up -d
```

### Run Katalon

Open:
TS_Main_Test

Click:
Run

---

## Expected Result

- API test passed
- Kafka consumer successfully received message
- Validation success
