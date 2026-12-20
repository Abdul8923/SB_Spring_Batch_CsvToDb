# 🚀 Spring Batch – CSV to MySQL

**A Spring Boot application demonstrating automated batch processing using Spring Batch, Spring Data JPA, and MySQL.**

## ⚡ Project Overview

This project reads customer records from a CSV file, processes them using Spring Batch, and stores the data in a MySQL database.

## 🛠️ Tech Stack

- Java 17
- Spring Boot 3.5.7
- Spring Batch
- Spring Data JPA & Hibernate
- MySQL
- Maven

## 🔄 Batch Processing Architecture

```text
       customers.csv
             |
             ▼
        ItemReader
             |
             ▼
       ItemProcessor
             |
             ▼
        ItemWriter
             |
             ▼
       MySQL Database
```

## 📂 CSV File Location

```text
src/main/resources/customers.csv
```

## ⚙️ Getting Started

**1. Clone Repository**

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

**2. Navigate to Project**

```bash
cd YOUR_PROJECT_FOLDER
```

**3. Build Application**

```bash
mvn clean install
```

**4. Run Application**

```bash
mvn spring-boot:run
```

## ▶️ Execute Batch Job

Trigger the batch job using Postman:

```http
GET http://localhost:8080/load
```

The application reads customer records from the CSV file and saves them into MySQL.

*Update the endpoint according to your controller configuration.*

## 🧩 Key Spring Batch Components

| Component | Responsibility |
|---|---|
| Job | Manages the batch process |
| Step | Defines individual processing stages |
| ItemReader | Reads CSV records |
| ItemProcessor | Processes customer data |
| ItemWriter | Saves records into MySQL |
| JobRepository | Maintains job execution metadata |

## 🎯 What I Learned

- Implementing batch processing with Spring Boot.
- Reading CSV files using `FlatFileItemReader`.
- Processing records using `ItemProcessor`.
- Writing records using `RepositoryItemWriter`.
- Integrating Spring Batch with MySQL using JPA.
- Executing batch jobs through REST APIs.

---

**👨‍💻 Author:** Sheikh Abdul Jabbar

**📌 Project:** CSV to MySQL Batch Processing
