package edu.ccrm.domain;

public class Instructor extends Person {
    private final String dept; // made final

    public Instructor(String id, String name, String email, String dept) {
        super(id, name, email);
        this.dept = dept;
    }

    public String getDept() {   // getter to actually use dept
        return dept;
    }

    @Override
    public String getRole() {
        return "Instructor";
    }

    @Override
    public String toString() {
        return super.toString() + " | Dept: " + dept;
    }
}