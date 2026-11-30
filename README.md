# 🎓 University Course Management

<p align="center">A Java console demo of a university department, its course catalogue, and student enrolments.</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge" alt="Java 21">
  <img src="https://img.shields.io/badge/Build-Maven-C71A36?style=for-the-badge" alt="Build Maven">
</p>

---

## 📌 What the project does

The demo creates a Computer Science department, adds two theory courses and one lab, enrols two students, and prints the department catalogue and each student's courses. The scenario is defined in Java and runs automatically. Enrolments exist in memory for the duration of the run.

---

## ▶️ Run locally

Install JDK 21 and Maven. From a terminal:

```bash
git clone https://github.com/SymbianDevAhmed/UniversityCourseManagement.git
cd UniversityCourseManagement
mvn compile
java -cp target/classes org.example.Main
```

In a Java IDE, open `pom.xml` as a Maven project and run [`org.example.Main`](src/main/java/org/example/Main.java).

---

## 🧪 What to expect

| Student | Courses |
|---|---|
| Ahmed | Java Fundamentals (Theory), Software Testing Lab (Lab) |
| Mohamed | Object-Oriented Programming (Theory), Software Testing Lab (Lab) |

To try a different scenario, change the courses or calls to `Student.enroll()` in [`Main.java`](src/main/java/org/example/Main.java), compile, and run again.

---

## 🧩 How the code is organised

| Class | Responsibility |
|---|---|
| `Main` | Creates the sample department, courses and students, then prints the results. |
| `Department` | Holds the department's course catalogue and students. |
| `Student` | Holds a student's name and enrolled courses. |
| `Course` | Abstract base class that keeps the course name and defines `getType()`. |
| `TheoryCourse`, `LabCourse` | Call the base constructor and override `getType()` and `toString()`. |

The department and student collections store courses as `Course` references. The concrete course determines the type and text printed at runtime, demonstrating inheritance and polymorphism. Browse the [Java source](src/main/java/org/example/) and [Maven configuration](pom.xml).

---

## 👨‍💻 Developer

**[Ahmed Gaber](https://github.com/SymbianDevAhmed)**
