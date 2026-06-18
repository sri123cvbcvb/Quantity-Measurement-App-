# 📏 Quantity Measurement Application

## 📌 Overview

This project implements a complete Quantity Measurement System from **UC1 to UC17**.

### It supports:

- Length
- Weight
- Volume
- Temperature
- Unit conversions
- Equality checks
- Arithmetic operations
- Spring Boot REST APIs
- Database persistence using JPA (H2)

---

## 🚀 Features

- Generic design using `IMeasurable`
- Type-safe `Quantity<U>` class
- Clean architecture (Controller → Service → Repository)
- Spring Boot + JPA integration
- H2 in-memory database
- REST API endpoints

---

## 🧱 Project Structure

```text
src/
└── main/
    ├── java/com/bridgelabz/
    │   ├── controller/
    │   ├── service/
    │   ├── repository/
    │   ├── entity/
    │   ├── util/
    │   └── exception/
    └── resources/
```

---

## 📘 Use Case Implementation (UC1 → UC17)

### 🔹 UC1 – Basic Equality

Compare two values in the same unit.

**Example:**

```text
1 ft == 1 ft
```

### 🔹 UC2 – Refactor

- Removed duplication
- Improved structure

### 🔹 UC3 – Cross Unit Comparison

**Example:**

```text
1 ft == 12 in
```

### 🔹 UC4 – Standard Conversion

- Added conversion logic for length units

### 🔹 UC5 – Addition

**Example:**

```text
1 ft + 2 in
```

### 🔹 UC6 – Yard Support

```text
1 yard = 3 ft
```

### 🔹 UC7 – Centimeter Support

```text
1 inch = 2.54 cm
```

### 🔹 UC8 – Volume Measurement

Added Liter and Gallon units.

```text
1 gallon = 3.78 liters
```

### 🔹 UC9 – Weight Measurement

Supported units:

- kg (base)
- g
- lb

### 🔹 UC10 – Generic Quantity Class

Introduced:

```java
Quantity<U>
```

Supports:

- `equals()`
- `add()`
- `conversion()`

### 🔹 UC11 – Temperature

Supported units:

- Celsius
- Fahrenheit

Conversion:

```text
°F = (°C × 9/5) + 32
```

### 🔹 UC12 – Type Safety

Prevents cross-category comparison.

**Example:**

```text
Length ≠ Weight
```

### 🔹 UC13 – Interface Design

Introduced:

```java
IMeasurable
```

### 🔹 UC14 – N-Tier Architecture

Layers:

- Controller
- Service
- Repository

### 🔹 UC15 – Exception Handling

Custom exceptions:

```java
QuantityMeasurementException
DatabaseException
```

### 🔹 UC16 – Database Integration

Added H2 database support.

**Entity:**

```java
QuantityMeasurementEntity
```

**Fields:**

- value
- unit
- operation
- result

### 🔹 UC17 – Spring Boot + JPA Integration

- JpaRepository used
- REST APIs created

---

## 🔌 API Endpoints

### Save Measurement

```http
POST /api/quantity
```

### Get All Measurements

```http
GET /api/quantity
```

### Get Total Count

```http
GET /api/quantity/count
```

---

## 🛠️ Tech Stack

- Java 17
- Spring Boot 3
- Spring Data JPA
- Maven
- H2 Database

---

## ▶️ Run Application

Build the project:

```bash
mvn clean install
```

Run the application:

```bash
mvn spring-boot:run
```

---

## 🌐 Access

### API

```text
http://localhost:8080/api/quantity
```

### H2 Console

```text
http://localhost:8080/h2-console
```
---

## 📌 Conclusion

This project demonstrates:

- Generic programming
- Clean architecture
- REST API development
- Database integration using Spring Boot
