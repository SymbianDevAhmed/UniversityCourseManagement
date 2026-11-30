
# 🎓 University Course Management System – Java

<p align="center">
  A Java Maven application demonstrating object-oriented design through university departments, course management, and student enrolment.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 21"/>
  <img src="https://img.shields.io/badge/Maven-Build_Tool-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven"/>
  <img src="https://img.shields.io/badge/OOP-Object--Oriented_Programming-3776AB?style=for-the-badge" alt="OOP"/>
  <img src="https://img.shields.io/badge/Interface-Console-1F4E78?style=for-the-badge" alt="Console"/>
</p>

---

## 📌 About the Project

The **University Course Management System** is a Java Maven project developed to practise Object-Oriented Programming (OOP), class inheritance, abstraction, polymorphism, and object relationships through a university course management scenario.

The application models a university department containing students and different types of courses. Students can enrol in theory and laboratory courses, while the department maintains collections of available courses and registered students.

The current implementation demonstrates a predefined academic scenario through a console application using in-memory data collections.

---

## ✨ Key Features

- 🏫 **Department Management** — Create a university department and maintain its students and available courses.
- 📚 **Course Management** — Create and organise theory-based and laboratory courses.
- 👤 **Student Management** — Represent students and maintain their enrolled courses.
- 📝 **Course Enrolment** — Associate students with one or more courses.
- 📋 **Course Catalogue** — Display all courses available within the department.
- 🎓 **Student Course Summary** — Display the courses associated with each student.
- 🔄 **Polymorphic Behaviour** — Handle different course types through a common abstract `Course` reference.
- 💻 **Console Demonstration** — Execute a predefined university enrolment scenario and display the results.

---

## 🧠 OOP Concepts Applied

| Concept | Description |
|---|---|
| **Classes and Objects** | Represent departments, students, and courses as Java objects. |
| **Encapsulation** | Organise object data within dedicated classes and provide access through methods. |
| **Abstraction** | Define common course properties and abstract behaviour in the `Course` class. |
| **Inheritance** | Extend the abstract `Course` class through `TheoryCourse` and `LabCourse`. |
| **Polymorphism** | Handle different course implementations through common `Course` references. |
| **Constructor Chaining** | Initialise inherited properties using `super(name)`. |
| **Method Overriding** | Provide specialised implementations of `getType()` and `toString()`. |
| **Association** | Connect departments, students, and courses through object references. |
| **Collections** | Use `List` and `ArrayList` to manage students and courses dynamically. |

---

## 🛠️ Technologies & Tools

<p align="center">
  <img src="https://img.shields.io/badge/IntelliJ_IDEA-IDE-000000?style=for-the-badge&logo=intellijidea&logoColor=white" alt="IntelliJ IDEA"/>
  <img src="https://img.shields.io/badge/Java-Collections_Framework-3776AB?style=for-the-badge" alt="Java Collections Framework"/>
  <img src="https://img.shields.io/badge/Git-Version_Control-F05032?style=for-the-badge&logo=git&logoColor=white" alt="Git"/>
  <img src="https://img.shields.io/badge/GitHub-Repository-181717?style=for-the-badge&logo=github&logoColor=white" alt="GitHub"/>
</p>

The project uses Java 21, Apache Maven, and the standard Java Collections Framework without external application dependencies or a database.

---

## 📂 Project Structure

```text
UniversityCourseManagement/
├── src/
│   └── main/java/org/example/
│       ├── Main.java
│       ├── Course.java
│       ├── TheoryCourse.java
│       ├── LabCourse.java
│       ├── Student.java
│       └── Department.java
├── .gitignore
├── pom.xml
└── README.md
```

### Class Responsibilities

| Class | Responsibility |
|---|---|
| [`Main`](src/main/java/org/example/Main.java) | Application entry point that demonstrates department creation, course management, and student enrolment. |
| [`Course`](src/main/java/org/example/Course.java) | Abstract base class defining common course properties and behaviour. |
| [`TheoryCourse`](src/main/java/org/example/TheoryCourse.java) | Represents a theory-based course and implements its specific behaviour. |
| [`LabCourse`](src/main/java/org/example/LabCourse.java) | Represents a laboratory course and implements its specific behaviour. |
| [`Student`](src/main/java/org/example/Student.java) | Maintains student information and enrolled courses. |
| [`Department`](src/main/java/org/example/Department.java) | Maintains department information, registered students, and available courses. |

---

## 🔗 System Architecture

```mermaid
classDiagram
    direction LR
    Course <|-- TheoryCourse
    Course <|-- LabCourse
    Department --> Student : manages
    Department --> Course : offers
    Student --> Course : enrols

    class Course {
        <<abstract>>
    }

    class TheoryCourse
    class LabCourse
    class Department
    class Student
```

The architecture uses an abstract `Course` class as the foundation for different course types. Both `TheoryCourse` and `LabCourse` inherit its common properties and provide their own implementations of course-specific behaviour.

The `Department` and `Student` classes maintain references to courses using Java collections.

### Application Workflow

```mermaid
graph TD
    A["Create University Department"] --> B["Create Theory and Lab Courses"]
    B --> C["Add Courses to Department"]
    C --> D["Create Students"]
    D --> E["Enrol Students in Courses"]
    E --> F["Add Students to Department"]
    F --> G["Display Available Courses"]
    G --> H["Display Student Enrolments"]
```

---

## 📚 Course Types

| Course Type | Class | Description |
|---|---|---|
| Theory | `TheoryCourse` | Represents a theory-based academic course. |
| Lab | `LabCourse` | Represents a practical laboratory course. |

Both course types extend the abstract `Course` class and implement the `getType()` method.

```java
Course javaCourse = new TheoryCourse("Java Fundamentals");

Course testingLab = new LabCourse("Software Testing Lab");
```

This approach allows the application to manage different course types through a unified collection:

```java
List<Course> courses;
```

The appropriate implementation of each overridden method is determined at runtime through polymorphism.

---

## ▶️ How to Run

### Prerequisites

- Java Development Kit (JDK 21)
- Apache Maven
- IntelliJ IDEA or another Java-compatible IDE
- Git (optional)

### 1. Clone the Repository

```bash
git clone https://github.com/SymbianDevAhmed/UniversityCourseManagement.git
cd UniversityCourseManagement
```

### 2. Configure the Project

1. Open the project directory in IntelliJ IDEA.
2. Import the project as a Maven project using `pom.xml`.
3. Set the Project SDK to JDK 21.
4. Reload the Maven project if required.

### 3. Run the Application

**Using IntelliJ IDEA**

1. Navigate to [`Main.java`](src/main/java/org/example/Main.java).
2. Run the `main()` method.
3. Review the department, available courses, and student enrolments displayed in the console.

**Using the Command Line**

From the project root:

```bash
mvn clean compile
java -cp target/classes org.example.Main
```

The demonstration runs automatically without requiring user input.

---

## 📊 Example Output

The predefined scenario creates a Computer Science department, three academic courses, and two students with different course enrolments.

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

### Department Summary

| Entity | Count |
|---|---:|
| Departments | 1 |
| Students | 2 |
| Available Courses | 3 |
| Theory Courses | 2 |
| Laboratory Courses | 1 |
| Course Enrolments | 4 |

### Student Enrolment Summary

| Student | Java Fundamentals | Software Testing Lab | Object-Oriented Programming |
|---|:---:|:---:|:---:|
| Ahmed | ✅ | ✅ | — |
| Mohamed | — | ✅ | ✅ |

---

## 📋 Project Scope

This project focuses on Java fundamentals and object-oriented modelling rather than a production-ready university management platform.

The current implementation uses predefined data and in-memory collections. It does not include an interactive menu, database persistence, student authentication, course capacity management, duplicate enrolment prevention, or automated tests.

---

## 🎯 Learning Objectives

- Apply Java fundamentals and Object-Oriented Programming to an academic management scenario.
- Design abstract classes and specialised implementations.
- Apply inheritance and runtime polymorphism.
- Implement constructor chaining and method overriding.
- Manage dynamic collections using `List` and `ArrayList`.
- Model relationships between departments, students, and courses.
- Organise Java applications using the standard Maven project structure.
- Coordinate object behaviour through method calls and shared references.
- Document application architecture and functionality.

---

## 👨‍💻 Author

**[Ahmed Gaber](https://github.com/SymbianDevAhmed)**
