# Phase 1: Microservices (Ordering & IAM)

This repository contains the first phase of the Microservices architecture implementation using Spring Boot.


In this phase, two collaborated microservices were developed:
1. IAM Service: Responsible for identity validation, which runs on port 5001
2. Ordering Service: Handles order creation and communicates with IAM Service for validation ,which runs on port 5000


- Pattern: Synchronous Request-Response.
- Technology: REST API using Spring RestTemplate

## How to Run
1. Ensure you have JDK 17 or higher installed.( i have JDK20)
2. Clone the repository.
3. Open iam-service and run: ./mvnw spring-boot:run  on Viusal Stuido code
4. Open ordering-service and run: ./mvnw spring-boot:run.

on your browser : 
http://localhost:5000/validate
http://localhost:5001/create-order