# 🏋️‍♂️ Personal Health & Fitness Tracker – Microservices Platform

A Spring Boot **microservices-based** platform that helps users:

- Maintain a **health profile** (age, height, weight, activity level, goals)
- Log **daily activities** (steps, workouts, etc.)
- Track **weight history & BMI progress**
- Log **meals and macros** (calories, protein, carbs, fat)
- Receive **email progress summaries**

The system is built with **Spring Boot 3**, **Spring Cloud**, **PostgreSQL**, and a simple **HTML/CSS/JS frontend**, with all backend services routed via a central **API Gateway**.

---

## 📦 Microservices Overview

This repository contains multiple Spring Boot services:

- `discovery-service` – Eureka service registry
- `api-gateway-service` – API Gateway (single entry point)
- `user-service` – user health profile
- `activity-service` – daily activity tracking
- `progress-service` – weight history & BMI summary
- `nutrition-service` – nutrition & macros tracking
- `notification-service` – email notifications (test + progress emails)
- `web-frontend` (optional, static) – HTML/CSS/JS frontend calling the gateway

---

## 🛠 Tech Stack

### Backend

- **Java 21**
- **Spring Boot 3.3.x**
- **Spring Web**
- **Spring Data JPA + Hibernate**
- **Spring Cloud Gateway 2023.x**
- **Spring Cloud Netflix Eureka**
- **Spring Mail** (notification-service)
- **Maven 3.x**

### Frontend

- **HTML5**
- **CSS3**
- **Vanilla JavaScript** (`fetch` to `/api/v1/...` via gateway)

### Databases

Each microservice uses its own **PostgreSQL** database:

- `user-service` → `userdb`
- `activity-service` → `activitydb`
- `progress-service` → `progressdb`
- `nutrition-service` → `nutritiondb`
- `notification-service` → (no DB currently required)

---

## 🏗 Architecture

### High-Level Diagram

```text
                    ┌────────────────────────────┐
                    │        Web Frontend        │
                    │      (HTML/CSS/JS)         │
                    └─────────────┬──────────────┘
                                  │  HTTP (fetch)
                                  ▼
                      ┌─────────────────────────┐
                      │   API Gateway (8089)    │
                      │  /api/v1/... routing    │
                      └───────┬─────────┬───────┘
                              │         │
                ┌─────────────┘         └─────────────┐
                ▼                                     ▼
       ┌────────────────┐                     ┌────────────────┐
       │ user-service    │   (profile:8090)   │ progress-service│
       │    userdb       │◀──────calls───────▶│  progressdb     │
       └────────┬───────┘                     └────────┬───────┘
                │                                      │
        ┌───────▼────────┐                      ┌──────▼───────────────┐
        │ activity-service│                      │ notification-service │
        │   activitydb    │                      │     (emails:8093)    │
        └───────┬────────┘                      └──────────────────────┘
                │
        ┌───────▼────────┐
        │ nutrition-serv │
        │  nutritiondb   │
        └────────────────┘

All services register with:
┌───────────────────────────┐
│   discovery-service       │
│   (Eureka: 8761)          │
└───────────────────────────┘



Project Structure

At the root, you’ll find:
fitness-tracker/
├── activity-service/
├── api-gateway-service/
├── discovery-service/
├── notification-service/
├── nutrition-service/
├── progress-service/
├── user-service/
└── (optionally web-frontend/)


Each microservice follows a similar package structure:
com.example.<servicename>
├── api.dto        # REST DTOs (request/response)
├── api1           # Controllers (HTTP endpoints)
├── common         # Shared utilities (e.g. @Connector annotation)
├── connector      # HTTP clients calling other services
│   └── dto        # DTOs used when consuming other services
├── domain         # JPA entities & enums (core domain model)
├── repository     # Spring Data JPA repositories
├── service        # Business logic + *ServiceApplication class*
└── resources      # application.properties, etc.
