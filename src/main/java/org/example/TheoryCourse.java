package org.example;

public class TheoryCourse extends Course {

    public TheoryCourse(String name) {
        super(name);
    }

    @Override
    public String getType() {
        return "Theory";
    }

    @Override
    public String toString() {
        return "TheoryCourse{name='" + name + "'}";
    }
}