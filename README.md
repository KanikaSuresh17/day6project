Mini Bug Tracker Console App

A simple Java console-based Bug Tracker application built using Java, Maven, JDBC, and PostgreSQL.

Features
Add Bugs
Add Tasks
View All Issues
Update Bug Status
Delete Bugs
Exception Handling
PostgreSQL Database Integration
Error Logging using error.log
Technologies Used
Java
Maven
PostgreSQL
JDBC
Project Structure
src/main/java/com/day6project
│
├── dao
├── models
├── services
├── exceptions
├── util
└── App.java
Database Setup

Create database:

CREATE DATABASE bug_tracker;

Create table:

CREATE TABLE bbugs (
    id SERIAL PRIMARY KEY,
    title VARCHAR(100),
    severity VARCHAR(50),
    assigned_to VARCHAR(100),
    status VARCHAR(50)
);
Database Configuration

Update database credentials inside:

src/main/java/com/day6project/util/DBUtil.java

Example:

private static final String URL =
"jdbc:postgresql://localhost:5432/bug_tracker";

private static final String USER = "postgres";

private static final String PASSWORD = "root@123";
Run the Project

Compile project:

mvn clean compile

Run application:

mvn exec:java "-Dexec.mainClass=com.day6project.App"
Sample Menu
===== Bug Tracker Menu =====
1. Add Bug
2. Add Task
3. View All Issues
4. Update Bug Status
5. Delete Bug
6. Exit
Author

Kanika 