# 🎓 Student Registration Portal

> A Desktop Application built with **Java Swing + Core Java + JDBC + PostgreSQL (Neon Cloud)**
> 
> College Mini Project | Demonstrates OOP, JDBC, GUI, SQL, Exception Handling

---

## 📌 Table of Contents

1. [Project Overview](#-project-overview)
2. [Tech Stack](#-tech-stack)
3. [Folder Structure](#-folder-structure)
4. [Java Concepts Used](#-java-concepts-used-with-explanation)
5. [Database Design](#-database-design)
6. [JDBC Explained](#-jdbc-explained)
7. [Application Flow](#-application-flow)
8. [Setup & Installation](#-setup--installation)
9. [How to Run](#-how-to-run)
10. [Screens & Features](#-screens--features)
11. [Admin Access](#-admin-access)
12. [Common Errors & Fixes](#-common-errors--fixes)
13. [config.properties — Database Credentials](#-configproperties--database-credentials)

---

## 📖 Project Overview

The **Student Registration Portal** is a desktop GUI application where:

- **Students** can register, login, view their profile, and update their details.
- **Admin** can view all registered students and delete any student record.

The app connects to a **PostgreSQL database hosted on Neon Cloud**, so no local database installation is needed. All data is stored and retrieved in real time using **JDBC (Java Database Connectivity)**.

---

## 🛠 Tech Stack

| Technology | Purpose |
|---|---|
| **Java (JDK 8+)** | Core programming language |
| **Java Swing** | GUI framework for desktop windows and forms |
| **JDBC** | API to connect Java code with the PostgreSQL database |
| **PostgreSQL** | Relational database to store student data |
| **Neon Cloud** | Cloud hosting for the PostgreSQL database (no local DB needed) |
| **Shell Scripts** | Automate compiling and running the project |

---

## 📁 Folder Structure

```
StudentPortal/
│
├── src/                          ← All Java source code (.java files)
│   │
│   ├── model/
│   │   └── Student.java          ← Blueprint/class representing a Student object
│   │
│   ├── dao/
│   │   └── StudentDAO.java       ← All database operations (INSERT, SELECT, UPDATE, DELETE)
│   │
│   ├── util/
│   │   └── DBConnection.java     ← Manages the JDBC connection to Neon PostgreSQL
│   │
│   └── ui/                       ← All GUI screens (Java Swing)
│       ├── WelcomeScreen.java    ← First screen — navigation hub
│       ├── RegistrationScreen.java  ← Student sign-up form
│       ├── StudentLoginScreen.java  ← Student login form
│       ├── StudentDashboard.java    ← Student's main menu after login
│       ├── ProfileScreen.java       ← Displays student profile details
│       ├── UpdateProfileScreen.java ← Form to edit profile
│       ├── AdminLoginScreen.java    ← Admin login (hardcoded credentials)
│       └── AdminDashboard.java      ← Admin panel: view all + delete students
│
├── lib/
│   └── postgresql-42.7.4.jar    ← PostgreSQL JDBC Driver (downloaded by setup.sh)
│
├── out/                          ← Compiled .class files go here (auto-created)
│
├── setup.sh                      ← Run ONCE when cloning for the first time
├── compile.sh                    ← Run after making any code changes
├── run.sh                        ← Run every time to start the app
│
├── database_setup.sql            ← SQL script to create the students table in Neon
├── config.properties             ← ⚠️ YOUR DB CREDENTIALS GO HERE (never push to GitHub)
├── .gitignore                    ← Excludes config.properties, out/, lib/ from Git
└── README.md                     ← This file
```

---

## 💡 Java Concepts Used (With Explanation)

This project covers almost every concept taught in a standard college Java course.

---

### 1. Classes and Objects

A **class** is a blueprint. An **object** is an instance of that blueprint.

```java
// Student.java — defines the Student class (blueprint)
public class Student {
    private int id;
    private String name;
    private String email;
}

// Creating an object (instance) of Student in RegistrationScreen.java
Student s = new Student(name, email, password, branch, semester);
```

Every student record in the database becomes a `Student` object in memory.

---

### 2. Encapsulation

**Encapsulation** means keeping fields `private` and providing `public` getters and setters to access them safely. This is a core OOP principle.

```java
// Fields are private — cannot be accessed directly from outside
private String name;
private String email;

// Public getter — allows reading the value
public String getName() { return name; }

// Public setter — allows changing the value
public void setName(String name) { this.name = name; }
```

Why? It protects data from being accidentally changed. No other class can do `student.name = "hack"` directly.

---

### 3. Constructors

A **constructor** is a special method called when an object is created using `new`. It initializes the object's fields.

```java
// Constructor used during Registration (no ID yet — DB generates it)
public Student(String name, String email, String password, String branch, int semester) {
    this.name = name;
    this.email = email;
    this.password = password;
    this.branch = branch;
    this.semester = semester;
}

// Constructor used when fetching from DB (ID is known)
public Student(int id, String name, String email, String password, String branch, int semester) {
    this.id = id;
    // ...
}
```

This project uses **constructor overloading** — two constructors with different parameters.

---

### 4. Method Overloading

Having **multiple methods with the same name but different parameters** is called overloading.

```java
// Two constructors — same name "Student", different parameters
public Student(String name, String email, ...)       { ... } // 5 params
public Student(int id, String name, String email, ...) { ... } // 6 params
```

Java decides which one to call based on the arguments you pass.

---

### 5. Access Modifiers

| Modifier | Meaning |
|---|---|
| `private` | Only accessible within the same class |
| `public` | Accessible from anywhere |
| `protected` | Accessible within the package and subclasses |

In this project:
- All fields in `Student.java` are `private` (encapsulation)
- All methods in `StudentDAO.java` are `public` (so UI screens can call them)
- DB credentials in `DBConnection.java` are `private static final`

---

### 6. Static Members

The `static` keyword means the member belongs to the **class itself**, not to any object.

```java
// DBConnection.java
private static Connection connection = null;

public static Connection getConnection() throws SQLException { ... }
```

Why `static` here? Because you want **one single shared connection** across the entire app — not a new connection object for every screen. You call it without creating an object:

```java
Connection con = DBConnection.getConnection(); // no "new" needed
```

---

### 7. Exception Handling

**Exception handling** prevents the program from crashing when something goes wrong (like DB connection failure).

```java
try {
    // Code that might fail
    connection = DriverManager.getConnection(URL, USER, PASSWORD);

} catch (SQLException e) {
    // What to do if it fails
    System.err.println("DB Error: " + e.getMessage());

} catch (ClassNotFoundException e) {
    // JDBC driver not found
    throw new SQLException("Driver missing!", e);
}
```

Every database operation in `StudentDAO.java` is wrapped in try-catch so the app shows a friendly error instead of crashing.

---

### 8. Interfaces & Event Handling (ActionListener)

Java Swing uses the `ActionListener` **interface** for button clicks. When a button is clicked, Swing calls `actionPerformed()` automatically.

```java
// Lambda style (shorthand, Java 8+)
btnLogin.addActionListener(e -> handleLogin());

// What it actually means (full form):
btnLogin.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        handleLogin();
    }
});
```

This is the **Observer / Event-Driven programming** pattern — the button "listens" for a click event.

---

### 9. Collections — ArrayList

`ArrayList` is a dynamic array from `java.util`. Used in the Admin Dashboard to hold all student records fetched from the database.

```java
// StudentDAO.java
public List<Student> getAllStudents() {
    List<Student> list = new ArrayList<>();

    while (rs.next()) {
        list.add(new Student(...)); // add each DB row as a Student object
    }
    return list;
}
```

---

### 10. Packages

Code is organized into **packages** (like folders for Java classes). This keeps things clean and avoids naming conflicts.

```java
package model;   // Student.java lives here
package dao;     // StudentDAO.java lives here
package util;    // DBConnection.java lives here
package ui;      // All screen files live here
```

When one package needs another:

```java
// In StudentLoginScreen.java (ui package)
import model.Student;     // import Student class from model package
import dao.StudentDAO;    // import StudentDAO from dao package
```

---

### 11. `this` Keyword

`this` refers to the **current object**. Used in constructors to distinguish between parameter names and field names when they are the same.

```java
public Student(String name, String email) {
    this.name = name;   // "this.name" = field, "name" = parameter
    this.email = email;
}
```

---

### 12. `final` Keyword

`final` means the value **cannot be changed** after it is set. Used for DB credentials so nobody accidentally overwrites them.

```java
private static final String URL      = "jdbc:postgresql://...";
private static final String USER     = "neondb_owner";
private static final String PASSWORD = "npg_xxx";
```

---

## 🗄 Database Design

The project uses a single table in PostgreSQL:

### Table: `students`

```sql
CREATE TABLE students (
    id       SERIAL PRIMARY KEY,   -- auto-incremented unique ID
    name     VARCHAR(100) NOT NULL,
    email    VARCHAR(100) NOT NULL UNIQUE,  -- no duplicate emails
    password VARCHAR(100) NOT NULL,
    branch   VARCHAR(50)  NOT NULL,
    semester INT          NOT NULL
);
```

| Column | Type | Description |
|---|---|---|
| `id` | SERIAL (auto int) | Unique ID, auto-generated by DB |
| `name` | VARCHAR(100) | Student's full name |
| `email` | VARCHAR(100) | Must be unique — used for login |
| `password` | VARCHAR(100) | Stored as plain text (college project) |
| `branch` | VARCHAR(50) | e.g. CSE, ECE, MECH |
| `semester` | INT | 1 to 8 |

---

## 🔌 JDBC Explained

**JDBC (Java Database Connectivity)** is a Java API that lets your Java program talk to a database.

### How it works — Step by Step

```
Java Code  →  JDBC API  →  JDBC Driver (.jar)  →  PostgreSQL Database (Neon Cloud)
```

### Key JDBC Classes Used

| Class | Purpose |
|---|---|
| `DriverManager` | Creates the connection to the database |
| `Connection` | Represents one active DB connection session |
| `PreparedStatement` | Runs SQL queries safely (prevents SQL injection) |
| `Statement` | Runs plain SQL queries (used for SELECT ALL) |
| `ResultSet` | Holds rows returned from a SELECT query |

### Example — How Registration Works in JDBC

```java
// 1. Write the SQL with ? as placeholders
String sql = "INSERT INTO students (name, email, password, branch, semester) VALUES (?, ?, ?, ?, ?)";

// 2. Get connection
Connection con = DBConnection.getConnection();

// 3. Create PreparedStatement
PreparedStatement ps = con.prepareStatement(sql);

// 4. Fill in the placeholders
ps.setString(1, student.getName());
ps.setString(2, student.getEmail());
ps.setString(3, student.getPassword());
ps.setString(4, student.getBranch());
ps.setInt(5, student.getSemester());

// 5. Execute the query
int rowsAffected = ps.executeUpdate();
```

### Why PreparedStatement instead of Statement?

```java
// ❌ UNSAFE — vulnerable to SQL Injection
String sql = "SELECT * FROM students WHERE email = '" + email + "'";

// ✅ SAFE — PreparedStatement escapes special characters
String sql = "SELECT * FROM students WHERE email = ?";
ps.setString(1, email);
```

### JDBC Operations in This Project

| Feature | SQL Query Type | Method in StudentDAO.java |
|---|---|---|
| Register | `INSERT` | `registerStudent()` |
| Login | `SELECT` with WHERE | `loginStudent()` |
| View Profile | `SELECT` with WHERE | `getStudentById()` |
| Update Profile | `UPDATE` | `updateStudent()` |
| View All Students | `SELECT` all rows | `getAllStudents()` |
| Delete Student | `DELETE` | `deleteStudent()` |
| Check Email Exists | `SELECT` | `emailExists()` |

---

## 🔄 Application Flow

```
App Starts
    │
    ▼
WelcomeScreen
    ├──► Student Registration ──► saves to DB ──► StudentLoginScreen
    │
    ├──► Student Login ──► verifies DB ──► StudentDashboard
    │                                           ├──► View Profile
    │                                           ├──► Update Profile
    │                                           └──► Logout
    │
    └──► Admin Login (admin/admin123)
              └──► AdminDashboard
                        ├──► View All Students (JTable)
                        ├──► Delete Student
                        └──► Logout
```

---

## ⚙️ Setup & Installation

### Prerequisites

| Requirement | Check Command | Install (Kali/Ubuntu) |
|---|---|---|
| Java JDK 8+ | `javac -version` | `sudo apt install default-jdk -y` |
| Git (optional) | `git --version` | `sudo apt install git -y` |
| Internet | — | Needed for Neon Cloud DB |

> **Java Swing** comes built into JDK — no separate install needed.
> **PostgreSQL locally** is NOT needed — the database is hosted on Neon Cloud.

---

### Step 1 — Get the Project

Either download the ZIP and extract it, or clone if on GitHub:

```bash
git clone <your-repo-url>
cd StudentPortal
```

---

### Step 2 — Create the Database Table

1. Go to **https://console.neon.tech**
2. Open your project → click **SQL Editor** in the left sidebar
3. Paste and run this SQL:

```sql
CREATE TABLE students (
    id       SERIAL PRIMARY KEY,
    name     VARCHAR(100) NOT NULL,
    email    VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    branch   VARCHAR(50)  NOT NULL,
    semester INT          NOT NULL
);
```

4. You should see `CREATE TABLE` as the result. ✅

---

### Step 3 — Create `config.properties`

This file holds your Neon database credentials. **It is never pushed to GitHub** (it's in `.gitignore`).

Create a file called `config.properties` in the **root of your project** (same level as `src/`, `lib/`, `run.sh`):

```
StudentPortal/
└── config.properties   ← create this file here
```

Paste this inside it and save:

```properties
DB_URL=jdbc:postgresql://ep-jolly-math-aobhtwb9.c-2.ap-southeast-1.aws.neon.tech/neondb?sslmode=require
DB_USER=neondb_owner
DB_PASSWORD=npg_4rNHBWvVn5sf
```

> ⚠️ **Important:** This file is read by `DBConnection.java` at runtime using `java.util.Properties`. If this file is missing or in the wrong folder, the app will fail to connect to the database.

Also create a `.gitignore` file in the same root folder to protect your credentials:

```
config.properties
out/
lib/
```

---

### Step 4 — Make Scripts Executable (One Time Only)

```bash
chmod +x setup.sh compile.sh run.sh
```

---

### Step 5 — Run Setup Script

```bash
./setup.sh
```

This script automatically:
- Creates the `out/` and `lib/` folders
- Downloads the PostgreSQL JDBC driver JAR into `lib/`
- Compiles all Java source files into `out/`

---

## 🚀 How to Run

### 🆕 First Time (after cloning)

```bash
chmod +x setup.sh compile.sh run.sh
./setup.sh
./run.sh
```

---

### ✅ Every Time After That

```bash
./run.sh
```

---

### ✏️ After Editing Any Code

```bash
./compile.sh
./run.sh
```

---

### What Each Script Does

| Script | What it does |
|---|---|
| `setup.sh` | Downloads JDBC jar + compiles everything. Run once. |
| `compile.sh` | Recompiles all Java files. Run after code changes. |
| `run.sh` | Starts the application. Run every time. |

---

## 🖥 Screens & Features

### Welcome Screen
The first screen that opens. Has 4 buttons:
- Student Login
- Student Registration
- Admin Login
- Exit

---

### Student Registration
- Fields: Name, Email, Password, Branch, Semester (dropdown)
- Validates all fields before submitting
- Checks if email already exists in DB (prevents duplicates)
- Uses `INSERT` SQL query via JDBC
- Shows success message and redirects to login

---

### Student Login
- Fields: Email, Password
- Runs a `SELECT` query to verify credentials
- If matched → opens Student Dashboard with the student's data
- If not matched → shows error message

---

### Student Dashboard
The home screen after login. Shows the student's name and 3 options:
- **View Profile** → opens a read-only profile window
- **Update Profile** → opens an edit form
- **Logout** → goes back to Welcome Screen

---

### View Profile
Displays the logged-in student's details in a clean read-only layout:
- Student ID, Name, Email, Branch, Semester

---

### Update Profile
- Pre-fills the form with current data
- Student can change: Name, Password, Branch, Semester
- Email cannot be changed (it's the unique identifier)
- Uses `UPDATE` SQL query via JDBC

---

### Admin Login
- Username: `admin`
- Password: `admin123`
- Credentials are hardcoded (no DB lookup needed)

---

### Admin Dashboard
- Loads all students from DB into a **JTable** on open
- **Refresh** button reloads the table
- **Delete Selected** — select a row, click delete → confirms → runs `DELETE` query
- **Logout** → back to Welcome Screen

---

## 🔐 Admin Access

```
Username : admin
Password : admin123
```

These are hardcoded in `AdminLoginScreen.java` as constants:

```java
private static final String ADMIN_USER = "admin";
private static final String ADMIN_PASS = "admin123";
```

This is acceptable for a college project. In a real-world app, admin credentials would be stored securely in the database with password hashing (e.g., BCrypt).

---

## ⚠️ Common Errors & Fixes

| Error Message | Cause | Fix |
|---|---|---|
| `javac: command not found` | JDK not installed | `sudo apt install default-jdk -y` |
| `ClassNotFoundException: org.postgresql.Driver` | JDBC JAR missing from classpath | Run `./setup.sh` to download the JAR |
| `relation "students" does not exist` | Table not created in Neon | Run the SQL from `database_setup.sql` in Neon SQL Editor |
| `Connection refused` | Wrong DB URL or no internet | Check `DBConnection.java` URL and internet connection |
| `FATAL: password authentication failed` | Wrong DB credentials | Recheck USER and PASSWORD in `DBConnection.java` |
| GUI doesn't open | Missing display (headless server) | Run on a machine with a desktop environment |
| `could not find or load main class ui.WelcomeScreen` | Not compiled yet or wrong classpath | Run `./compile.sh` then `./run.sh` |

---

## 📚 Summary of All Java Concepts Demonstrated

| Concept | Where in Project |
|---|---|
| Class & Object | `Student.java` — blueprint; objects created in every screen |
| Encapsulation | `Student.java` — private fields, public getters/setters |
| Constructor | `Student.java` — two overloaded constructors |
| Constructor Overloading | `Student.java` — same name, different parameters |
| Method Overloading | Multiple constructors in `Student.java` |
| Static members | `DBConnection.java` — `static` connection and method |
| Final keyword | `DBConnection.java` — `final` credentials, `AdminLoginScreen.java` |
| Access Modifiers | `private` fields, `public` methods throughout |
| Exception Handling | Try-catch in every method of `StudentDAO.java` |
| Interface (ActionListener) | Every button's click event in all UI screens |
| Collections (ArrayList) | `StudentDAO.getAllStudents()` returns `List<Student>` |
| Packages & Imports | `model`, `dao`, `util`, `ui` packages |
| `this` keyword | `Student.java` constructors |
| JDBC | `DBConnection.java`, `StudentDAO.java` |
| Event-Driven Programming | All Swing button listeners |
| JTable | `AdminDashboard.java` — displays all students |

---

## 🔑 `config.properties` — Database Credentials

This project reads the Neon database credentials from a file called `config.properties` instead of hardcoding them directly in Java. This is the **standard Java way** of handling external configuration.

### Why not hardcode credentials?

If you push your project to GitHub with hardcoded credentials in `.java` files, anyone can see your database username and password. Using `config.properties` + `.gitignore` keeps them private.

### Where to place it

```
StudentPortal/
├── src/
├── lib/
├── config.properties   ← RIGHT HERE, in the root folder
├── run.sh
└── ...
```

### What to put inside it

```properties
DB_URL=jdbc:postgresql://ep-jolly-math-aobhtwb9.c-2.ap-southeast-1.aws.neon.tech/neondb?sslmode=require
DB_USER=neondb_owner
DB_PASSWORD=npg_4rNHBWvVn5sf
```

### How Java reads it (`DBConnection.java`)

```java
Properties props = new Properties();
FileInputStream fis = new FileInputStream("config.properties");
props.load(fis);

URL      = props.getProperty("DB_URL");
USER     = props.getProperty("DB_USER");
PASSWORD = props.getProperty("DB_PASSWORD");
```

`java.util.Properties` is a built-in Java class — no extra library needed. It reads `key=value` pairs from the file and lets you fetch them by key name.

### Protect it with `.gitignore`

Create a `.gitignore` file in the root folder with this content:

```
config.properties
out/
lib/
```

This tells Git to never track these files. So your credentials stay on your machine only.

> ⚠️ **If you clone this project on a new machine**, you must manually create `config.properties` again with your credentials — it won't be in the repo.

---

> **Note:** This project is intentionally kept simple for educational purposes. In production software, passwords would be hashed, SQL queries would have further validation, and the admin system would be more robust.