# Java JDBC Integration with PostgreSQL

This project demonstrates how to connect a Java application with a PostgreSQL database using JDBC (Java Database Connectivity). It covers database connection setup, user data handling, and testing database operations through Java classes.

---

## 🚀 Features

- Java application integrated with PostgreSQL using JDBC
- Centralized database connection handling
- User entity representation using Java classes
- Database connection testing via main driver class
- Use of PostgreSQL JDBC Driver

---

## 🛠️ Technologies Used

- Java (Core Java)
- JDBC (Java Database Connectivity)
- PostgreSQL Database
- PostgreSQL JDBC Driver
- SQL

---

## 📂 Project Structure


---

## 🔗 Database Connection

The `DBConnection` class is responsible for:
- Loading the PostgreSQL JDBC driver
- Establishing a connection to the database
- Returning a `Connection` object for database operations

---

## 🧪 Testing the Application

The `TestDB` class:
- Uses the `DBConnection` class to connect to PostgreSQL
- Verifies successful database connectivity
- Can be extended to perform CRUD operations

---

## ⚙️ Setup Instructions

1. Install **PostgreSQL** and create a database.
2. Update database credentials in `DBConnection.java`:
   - Database URL
   - Username
   - Password
3. Add `postgresql-42.7.7.jar` to your project classpath.
4. Compile and run `TestDB.java`.

---

## 📌 Sample JDBC URL Format

```java
jdbc:postgresql://localhost:5432/your_database_name
