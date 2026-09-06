package org.example;

public class Main {

    public static void main(String[] args) {

        // Create a department
        Department department = new Department("Computer Science");

        // Create courses
        Course javaCourse = new TheoryCourse("Java Fundamentals");
        Course testingLab = new LabCourse("Software Testing Lab");
        Course oopCourse = new TheoryCourse("Object-Oriented Programming");

        // Add courses to department
        department.addCourse(javaCourse);
        department.addCourse(testingLab);
        department.addCourse(oopCourse);

        // Create students
        Student student1 = new Student("Ahmed");
        Student student2 = new Student("Mohamed");

        // Enroll students in different courses
        student1.enroll(javaCourse);
        student1.enroll(testingLab);

        student2.enroll(oopCourse);
        student2.enroll(testingLab);

        // Add students to department
        department.addStudent(student1);
        department.addStudent(student2);

        // Display department
        System.out.println("Department: " + department.getName());

        // Display all courses
        System.out.println("\nAll Courses:");

        for (Course course : department.getCourses()) {
            System.out.println(course + " - Type: " + course.getType());
        }

        // Display courses of each student
        System.out.println("\nStudent Courses:");

        for (Student student : department.getStudents()) {
            System.out.println(student.getName() + ":");

            for (Course course : student.getCourses()) {
                System.out.println("  - " + course + " - Type: " + course.getType());
            }

            System.out.println();
        }
    }
}