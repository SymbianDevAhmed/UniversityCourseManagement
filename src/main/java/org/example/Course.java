package org.example;

public abstract class Course {

    protected String name;

    public Course(String name) {
        this.name = name;
    }

    public abstract String getType();

    public String getName() {
        return name;
    }
}