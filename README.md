# Student Result Management System

## 📌 About Project

Student Result Management System is a Java console-based application developed using Object-Oriented Programming (OOP) concepts.

The project allows users to add student information, store records, calculate results, view student details, and search student records through a command-line interface.

This project mainly focuses on implementing core Java OOP principles with a simple console application.

---

# 🚀 Features

- Add Student Details
- Store Student Information
- View Student Records
- Search Student by Roll Number
- Calculate Total Marks
- Calculate Percentage
- Generate Grade
- Validate Marks
- Console-Based User Interaction

---

# 🛠 Technologies Used

- Java
- Object-Oriented Programming
- Java Collections Framework
- Exception Handling
- Command Line Interface (CLI)

---

# 🧠 OOP Concepts Implemented

## Class and Object

Classes are created for Student, Result, and service operations.

Objects are used to store and process student data.

## Encapsulation

Student data is protected using private variables.

Access is provided using getter methods.

## Inheritance

Student class inherits common properties from the Person class.

Example:

Person

⬇️

Student

## Abstraction

Implemented using:

- Abstract class (Person)
- Interface (ExamOperations)

## Polymorphism

Implemented using:

- Method Overriding
- Interface reference with implementation object

Example:

```java
ExamOperations service = new ResultService();
```

## Exception Handling

Custom exception is created:

```java
InvalidMarksException
```

It prevents invalid marks entry.

---

# 📂 Project Structure

```text
Student-Result-Management-System

│
├── src
│   |
│   ├── Main.java
│   ├── Person.java
│   ├── Student.java
│   ├── Result.java
│   ├── ResultService.java
│   ├── ExamOperations.java
│   └── InvalidMarksException.java
│
├── screenshots
│   |
│   ├── student creation.PNG
│   ├── student view.PNG
│   ├── student search.PNG
│   └── student exit.PNG
│
└── README.md
```

---

# ⚙️ How To Run

Clone the repository:

```bash
git clone repository-link
```

Go inside the src folder:

```bash
cd src
```

Compile Java files:

```bash
javac *.java
```

Run application:

```bash
java Main
```

---

# 📸 Screenshots

## Add Student

![Add Student](screenshots/student%20creation.PNG)

---

## View Student Result

![View Student](screenshots/student%20view.PNG)

---

## Search Student

![Search Student](screenshots/student%20search.PNG)

---

## Exit Application

![Exit](screenshots/student%20exit.PNG)

---

# 📊 Sample Operations

When the program starts:

```
===== STUDENT RESULT SYSTEM =====

1. Add Student
2. View Students
3. Search Student
4. Exit

Enter Choice:
```

Example Result:

```
Name       : Naresh K
Age        : 19
Roll No    : 710724104099
Department : CSE

Total      : 300
Percentage : 100.0
Grade      : A
```

---

# 🎯 Project Objective

The main objective of this project is to understand and implement Java Object-Oriented Programming concepts by creating a real-time console application.

---

# 👨‍💻 Author

Developed by **Naresh K**
