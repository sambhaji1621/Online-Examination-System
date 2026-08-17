Online Examination System

A console-based Java application built to conduct digital tests, manage student records, and track exam results. This project applies Object-Oriented Programming principles and integrates a MySQL database using JDBC for persistent data storage.

Key Features

* Role-Based Access Control: Separate menus and permissions for Administrators and Students.
* Database Integration: Fully connected to a MySQL database using JDBC to store users, questions, and test results permanently.
* Admin Capabilities:
* Add and delete multiple-choice questions.
* Register new student accounts.
* View all registered students and all past exam results.


* Student Capabilities:
* Take automated exams pulling live questions from the database.
* Receive instant score calculation upon completion.


* Secure Configuration: Database credentials are kept secure and separate from the source code using a config.properties file.
* Crash-Proof Inputs: Comprehensive try-catch exception handling ensures the application handles typos and incorrect inputs smoothly without crashing.

Technologies Used

* Language: Core Java (JDK 8+)
* Database: MySQL
* Connectivity: JDBC (mysql-connector-j JAR)
* Configuration: Java Properties file handling

Database Setup

Before running the application, you must set up the MySQL database. Run the following SQL script in your MySQL Workbench or command line:

CREATE DATABASE examsystem;
USE examsystem;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(50) NOT NULL,
    role VARCHAR(10) NOT NULL
);

CREATE TABLE questions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    q_text VARCHAR(255) NOT NULL,
    opt1 VARCHAR(100) NOT NULL,
    opt2 VARCHAR(100) NOT NULL,
    opt3 VARCHAR(100) NOT NULL,
    opt4 VARCHAR(100) NOT NULL,
    correct_opt INT NOT NULL
);

CREATE TABLE results (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    score INT NOT NULL,
    total_marks INT NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(id)
);

-- Insert the default admin account
INSERT INTO users (username, password, role) VALUES ('admin', 'admin123', 'admin');


Installation and Setup

1. Clone the Repository
Download or clone this repository to your local machine and open it in your preferred IDE (like Eclipse).
2. Add the MySQL Connector
Ensure that the mysql-connector-j.jar file is added to your project's Build Path so Java can communicate with MySQL.
3. Configure the Database Connection
In the root folder of the project (outside the src folder), create a file named config.properties. Add your MySQL connection details exactly like this:

properties
db.url=jdbc:mysql://localhost:3306/examsystem
db.username=root
db.password=your_mysql_password

4. Run the Application
Run the MainSevice.java file. Use the default admin credentials (Username: admin, Password: admin123) to log in and start adding questions and students.
