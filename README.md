# 🎓 University Course Management – Java

<p align="center">
  A Java console demo that models a department, its course catalogue, and student enrolments.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 21"/>
  <img src="https://img.shields.io/badge/Maven-Build_Tool-C71A36?style=for-the-badge" alt="Maven Build_Tool"/>
  <img src="https://img.shields.io/badge/OOP-Object--Oriented_Programming-3776AB?style=for-the-badge" alt="OOP Object--Oriented_Programming"/>
</p>

---

## 📌 About the Project

The demo creates a Computer Science department, adds two theory courses and one lab, enrols two students, and prints the department catalogue and each student's courses. The scenario is defined in Java and runs automatically. Enrolments exist in memory for the duration of the run.

---

## ✨ Key Features

- 📋 Create theory and lab courses.
- ⚙️ Add students and enrol them in courses.
- 📊 Print the catalogue and each student's enrolments.

---

## 🚀 First demo

| Student | Courses |
|---|---|
| Ahmed | Java Fundamentals (Theory), Software Testing Lab (Lab) |
| Mohamed | Object-Oriented Programming (Theory), Software Testing Lab (Lab) |

To try a different scenario, change the courses or calls to `Student.enroll()` in [`Main.java`](src/main/java/org/example/Main.java), compile, and run again.

---

## 🧠 OOP Concepts Applied

| Class | Responsibility |
|---|---|
| `Main` | Creates the sample department, courses and students, then prints the results. |
| `Department` | Holds the department's course catalogue and students. |
| `Student` | Holds a student's name and enrolled courses. |
| `Course` | Abstract base class that keeps the course name and defines `getType()`. |
| `TheoryCourse`, `LabCourse` | Call the base constructor and override `getType()` and `toString()`. |

The department and student collections store courses as `Course` references. The concrete course determines the type and text printed at runtime, demonstrating inheritance and polymorphism. Browse the [Java source](src/main/java/org/example/) and [Maven configuration](pom.xml).

---

## 🛠️ Technologies & Tools

<p align="center">
  <img src="https://img.shields.io/badge/Maven-Build_Tool-C71A36?style=for-the-badge" alt="Maven Build_Tool"/>
  <img src="https://img.shields.io/badge/GitHub-Repository-181717?style=for-the-badge&logo=github&logoColor=white" alt="GitHub Repository"/>
</p>

Maven compiles the Java sources.

---

## 📂 Project Structure

```text
UniversityCourseManagement/
├── src/main/java/org/example/
│   ├── Course.java
│   ├── TheoryCourse.java
│   ├── LabCourse.java
│   ├── Department.java
│   ├── Student.java
│   └── Main.java
├── pom.xml
└── README.md
```

---

## ▶️ How to Run

Install JDK 21 and Maven. From a terminal:

```bash
git clone https://github.com/SymbianDevAhmed/UniversityCourseManagement.git
cd UniversityCourseManagement
mvn compile
java -cp target/classes org.example.Main
```

In a Java IDE, open `pom.xml` as a Maven project and run [`org.example.Main`](src/main/java/org/example/Main.java).

---

## 🎯 Learning Objectives

- Apply abstraction, inheritance, and polymorphism to courses.

---

## 👨‍💻 Developer

**[Ahmed Gaber](https://github.com/SymbianDevAhmed)**
