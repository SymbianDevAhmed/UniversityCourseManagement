package org.example;

public class LabCourse extends Course {

    public LabCourse(String name) {
        super(name);
    }

    @Override
    public String getType() {
        return "Lab";
    }

    @Override
    public String toString() {
        return "LabCourse{name='" + name + "'}";
    }
}