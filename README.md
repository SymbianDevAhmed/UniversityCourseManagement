# 🎓 Java OOP - University Course Management System

> A Java Maven console application that simulates a simple university department and course enrollment system.

---

## 📌 Project Overview

The project demonstrates core **Object-Oriented Programming (OOP)** concepts in Java, including:

- Abstraction
- Inheritance
- Polymorphism
- Constructor Chaining
- Method Overriding

The system represents a university department that manages different types of courses and students.

The application supports:

- Creating a university department.
- Creating Theory and Lab courses.
- Adding courses to a department.
- Creating students.
- Enrolling students in different courses.
- Displaying all available courses.
- Displaying the courses enrolled by each student.

---

## ✨ Features

- 🏫 Manage a university department.
- 📚 Create Theory and Lab courses.
- 👨‍🎓 Create and manage students.
- 📝 Enroll students in different courses.
- 📋 Display all available courses.
- 🎓 Display courses enrolled by each student.
- 🔄 Handle different course types through polymorphism.
- 🧩 Demonstrate relationships between departments, students, and courses.

---

## 🧩 Class Structure

```text
Course (Abstract)
├── TheoryCourse
└── LabCourse

Department
├── Students
└── Courses

Student
└── Courses
```

---

## 📚 Classes

### 📖 **`Course`**

An abstract base class for all courses.

**Attributes:**

- `name` — Course name

**Main Methods:**

- Constructor
- `getType()`
- `toString()`

---

### 📘 **`TheoryCourse`**

Represents a theory-based course.

**Extends:**

- `Course`

**Main Methods:**

- Constructor
- `getType()`
- `toString()`

---

### 🧪 **`LabCourse`**

Represents a laboratory course.

**Extends:**

- `Course`

**Main Methods:**

- Constructor
- `getType()`
- `toString()`

---

### 👨‍🎓 **`Student`**

Represents a university student and the courses they are enrolled in.

**Main Responsibilities:**

- Store student information.
- Store enrolled courses.
- Enroll in courses.
- Display enrolled courses.

---

### 🏫 **`Department`**

Represents a university department.

**Main Responsibilities:**

- Store available courses.
- Store students.
- Add courses.
- Add students.
- Manage course enrollment.

---

### ▶️ **`Main`**

The entry point of the application.

It creates the department, courses, and students, performs course enrollment, and displays the results in the console.

---

## 🧠 OOP Concepts Demonstrated

### 🔹 **Abstraction**

`Course` is an abstract class that contains the common `name` attribute and the abstract `getType()` method.

---

### 🔹 **Inheritance**

`TheoryCourse` and `LabCourse` extend the `Course` abstract class.

```text
Course
├── TheoryCourse
└── LabCourse
```

---

### 🔹 **Polymorphism**

Both course types are stored using the parent type:

```java
List<Course>
```

This allows the program to handle `TheoryCourse` and `LabCourse` objects through the common `Course` reference.

---

### 🔹 **Constructor Chaining**

Child classes use:

```java
super(name);
```

to call the constructor of the parent `Course` class.

---

### 🔹 **Method Overriding**

Both `TheoryCourse` and `LabCourse` override:

```java
getType()
```

and

```java
toString()
```

to provide their own implementations.

---

## 🛠️ Technologies Used

<div align="center">

<img src="https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 21">
<img src="https://img.shields.io/badge/Maven-3.9+-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven 3.9+">
<img src="https://img.shields.io/badge/IntelliJ%20IDEA-2026.2-000000?style=for-the-badge&logo=intellijidea&logoColor=white" alt="IntelliJ IDEA 2026.2">
<img src="https://img.shields.io/badge/Git-F05032?style=for-the-badge&logo=git&logoColor=white" alt="Git">
<img src="https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white" alt="GitHub">

</div>

---

## 🏗️ Project Structure

```text
UniversityCourseManagementSystem/
├── src/
│   └── main/
│       └── java/
│           └── org/
│               └── example/
│                   └── universitycoursemanagementsystem/
│                       ├── Course.java
│                       ├── TheoryCourse.java
│                       ├── LabCourse.java
│                       ├── Student.java
│                       ├── Department.java
│                       └── Main.java
├── .gitignore
├── pom.xml
└── README.md
```

---

## ▶️ How to Run

### Prerequisites

Make sure you have:

- Java JDK 21 or later.
- Maven.
- IntelliJ IDEA or another Java IDE.

### Steps

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Make sure Maven dependencies are loaded.
4. Open `Main.java`.
5. Run the `main()` method.
6. Review the courses and student enrollments displayed in the console.

---

## 📊 Example Output

```text
Department: Computer Science

All Courses:
TheoryCourse{name='Java Fundamentals'} - Type: Theory
LabCourse{name='Software Testing Lab'} - Type: Lab
TheoryCourse{name='Object-Oriented Programming'} - Type: Theory

Student Courses:
Ahmed:
- TheoryCourse{name='Java Fundamentals'} - Type: Theory
- LabCourse{name='Software Testing Lab'} - Type: Lab

Mohamed:
- TheoryCourse{name='Object-Oriented Programming'} - Type: Theory
- LabCourse{name='Software Testing Lab'} - Type: Lab
```

---

## 📊 Course Types

| Course Type | Class | Description |
|---|---|---|
| Theory | `TheoryCourse` | Represents a theory-based course |
| Lab | `LabCourse` | Represents a practical laboratory course |

---

## 🔗 Object Relationships

```text
Department
   │
   ├── List<Student>
   │       │
   │       └── List<Course>
   │
   └── List<Course>
           │
           ├── TheoryCourse
           └── LabCourse
```

The project demonstrates how objects can be related and managed using Java collections and inheritance.

---

## 🎯 Learning Objective

The purpose of this project is to strengthen practical understanding of **Java Object-Oriented Programming** by building a simple university course management system.

The project provides practical experience with:

- Designing abstract classes.
- Applying inheritance.
- Implementing polymorphism.
- Using constructor chaining.
- Overriding methods.
- Working with `List<Course>`.
- Managing students and courses.
- Creating relationships between objects.
- Building a console-based Java application.

---

## 👨‍💻 Author

**Ahmed Gaber**
