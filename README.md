# 🐞 BugTrackerFX

A desktop-based Bug Tracking System built using JavaFX and MySQL.

## 📌 Features

- Report new bugs
- Assign bugs to developers
- Set bug severity and priority
- Track bug status
- Store bug information in MySQL database
- View all reported bugs in a table

## 🛠 Technologies Used

- Java 21
- JavaFX
- MySQL
- JDBC
- IntelliJ IDEA

## 📂 Project Structure

```
BugTrackerFX
│
├── src/
│   ├── MainApp.java
│   ├── LoginApp.java
│   ├── Bug.java
│   ├── BugService.java
│   └── DBConnection.java
│
├── lib/
│   ├── mysql-connector-j-9.6.0.jar
│   └── JavaFX libraries
│
└── .gitignore
```

## 🗄 Database Schema

### Table: bugs

| Column | Type |
|----------|----------|
| id | INT AUTO_INCREMENT PRIMARY KEY |
| title | VARCHAR(255) |
| severity | VARCHAR(50) |
| priority | VARCHAR(50) |
| status | VARCHAR(50) |
| assignedTo | VARCHAR(100) |

## ⚙️ Setup Instructions

### 1. Clone Repository

```bash
git clone https://github.com/SejalB05/BugTrackerFX.git
```

### 2. Create Database

```sql
CREATE DATABASE bugtracker;

USE bugtracker;

CREATE TABLE bugs (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255),
    severity VARCHAR(50),
    priority VARCHAR(50),
    status VARCHAR(50),
    assignedTo VARCHAR(100)
);
```

### 3. Configure Database Connection

Update the database credentials in:

```java
DBConnection.java
```

Example:

```java
private static final String URL =
"jdbc:mysql://localhost:3306/bugtracker";

private static final String USER = "root";
private static final String PASSWORD = "your_password";
```

### 4. Run Application

Make sure JavaFX SDK is configured and run:

```bash
MainApp.java
```

## 📸 Screenshots

### Main window
![Main window](Screenshots/Main_Window.png)

### Report a bug
![Report bug](Screenshots/AddBug.png)

### Assign a bug
![Assign bug](Screenshots/AssignBug.png)

### Fix a bug
![Fix bug](Screenshots/FixBug.png)

### Close a bug
![Close bug](Screenshots/CloseBug.png)

## 🚀 Future Enhancements

- User Authentication
- Role-based Access Control
- Bug Search & Filtering
- Dashboard Analytics
- Email Notifications
- Project Management Module

## 👩‍💻 Author

**Sejal Barapatre**

GitHub: https://github.com/SejalB05
