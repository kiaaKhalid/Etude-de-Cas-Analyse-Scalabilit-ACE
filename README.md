# API Scalability Analysis

[![Java Version](https://img.shields.io/badge/Java-17-orange)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-brightgreen)](https://spring.io/projects/spring-boot)
[![License](https://img.shields.io/badge/License-MIT-blue)](LICENSE)

> **Comprehensive analysis of API scalability and performance comparing REST, SOAP, GraphQL, and gRPC protocols through a real-world hotel management use case.**

**Author:** KIAA Khalid

---

## 📋 Table of Contents

- [Overview](#overview)
- [Architecture](#architecture)
- [Technologies](#technologies)
- [Getting Started](#getting-started)
- [API Endpoints](#api-endpoints)
- [Performance Testing](#performance-testing)
- [Project Structure](#project-structure)

---

## 🎯 Overview

This project provides a practical case study for comparing the scalability and performance characteristics of modern API technologies. It implements a complete hotel booking system exposed through four different API protocols.

### Key Features

- **Multi-Protocol Support**: REST, SOAP, GraphQL, and gRPC
- **Real-World Use Case**: Hotel booking management system
- **Performance Analysis**: JMeter test plans included
- **Complete Documentation**: Javadoc for all classes
- **Docker Support**: Easy database setup

---

## 🏗 Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                    API Scalability Analysis                      │
├─────────────────────────────────────────────────────────────────┤
│                                                                  │
│  ┌─────────────┐ ┌─────────────┐ ┌─────────────┐ ┌────────────┐ │
│  │  REST API   │ │  SOAP API   │ │  GraphQL    │ │   gRPC     │ │
│  │  (8080)     │ │  (8080)     │ │  (8080)     │ │  (9090)    │ │
│  └──────┬──────┘ └──────┬──────┘ └──────┬──────┘ └─────┬──────┘ │
│         └───────────────┴───────────────┴──────────────┘        │
│                              │                                   │
│                    ┌─────────▼──────────┐                        │
│                    │ HotelManagement    │                        │
│                    │     Service        │                        │
│                    └─────────┬──────────┘                        │
│                              │                                   │
│                    ┌─────────▼──────────┐                        │
│                    │   Repositories     │                        │
│                    └─────────┬──────────┘                        │
│                              │                                   │
│                    ┌─────────▼──────────┐                        │
│                    │   MySQL Database   │                        │
│                    └────────────────────┘                        │
└─────────────────────────────────────────────────────────────────┘
```

---

## 🛠 Technologies

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 17 | Programming Language |
| Spring Boot | 3.2.0 | Application Framework |
| Spring Data JPA | 3.2.0 | Data Access Layer |
| MySQL | 8.0 | Relational Database |
| Apache CXF | 4.0.3 | SOAP Web Services |
| Spring GraphQL | 1.2.0 | GraphQL Support |
| gRPC | 1.58.0 | High-Performance RPC |
| Lombok | Latest | Boilerplate Reduction |
| Docker | Latest | Containerization |

---

## 🚀 Getting Started

### Prerequisites

- Java 17+
- Maven 3.8+
- Docker & Docker Compose

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/kiaaKhalid/Etude-de-Cas-Analyse-Scalabilit-ACE.git
   cd Etude-de-Cas-Analyse-Scalabilit-ACE
   ```

2. **Start the database**
   ```bash
   docker-compose up -d
   ```

3. **Build the project**
   ```bash
   mvn clean compile
   ```

4. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

---

## 📡 API Endpoints

### REST API

Base URL: `http://localhost:8080/api/rest`

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/reservations` | Create a booking |
| GET | `/reservations/{id}` | Get booking by ID |
| GET | `/reservations` | Get all bookings |
| PUT | `/reservations/{id}` | Update a booking |
| DELETE | `/reservations/{id}` | Delete a booking |
| POST | `/guests` | Register a guest |
| POST | `/rooms` | Add a room |

### SOAP API

WSDL: `http://localhost:8080/soap-api/bookings?wsdl`

### GraphQL

- Endpoint: `http://localhost:8080/graphql`
- GraphiQL UI: `http://localhost:8080/graphiql`

### gRPC

Port: `9090` | Proto file: `src/main/proto/booking.proto`

---

## 📊 Performance Testing

JMeter test plans are available in the `jmeter/` directory.

```bash
# Run REST API test
jmeter -n -t jmeter/REST-Test-Plan.jmx -l results.csv

# Run GraphQL test
jmeter -n -t jmeter/GraphQL-Test-Plan.jmx -l results.csv
```

See `jmeter/GUIDE-JMETER.md` for detailed instructions.

---

## 📁 Project Structure

```
src/main/java/com/kiaa/apianalysis/
├── ApiScalabilityAnalysisApplication.java
├── config/
│   └── SoapWebServiceConfig.java
├── controller/
│   ├── graphql/
│   │   └── GraphqlBookingController.java
│   └── rest/
│       ├── GuestController.java
│       ├── RestBookingController.java
│       └── RoomController.java
├── entity/
│   ├── Booking.java
│   ├── Guest.java
│   └── Room.java
├── grpc/
│   └── GrpcBookingServiceImpl.java
├── repository/
│   ├── BookingRepository.java
│   ├── GuestRepository.java
│   └── RoomRepository.java
├── service/
│   └── HotelManagementService.java
└── soap/
    ├── BookingSoapService.java
    └── BookingSoapServiceImpl.java
```

---

## 👤 Author

**KIAA Khalid**

- GitHub: [@kiaaKhalid](https://github.com/kiaaKhalid)

---

## 📄 License

This project is licensed under the MIT License.
