package edu.ccrm.domain;
import java.util.*;

public class Student extends Person {
    private final String regNo;
    private boolean active = true;
    private final List<String> enrolledCourses = new ArrayList<>();
    private final Map<String, Grade> grades = new HashMap<>();

    public Student(String id, String regNo, String name, String email) {
        super(id, name, email);
        this.regNo = regNo;
    }

    public String getRegNo(){ return regNo; }
    public void deactivate(){ active=false; }
    public void enrollCourse(String code){ enrolledCourses.add(code); }
    public void setGrade(String code, Grade g){ grades.put(code,g); }
    public double calculateGPA(){
        if(grades.isEmpty()) return 0;
        int totalPoints=0, total=0;
        for(Grade g: grades.values()){
            totalPoints += g.getPoints();
            total++;
        }
        return (double) totalPoints / total;
    }
    @Override public String getRole(){ return "Student"; }
    @Override public String toString(){
        return super.toString()+" regNo="+regNo+" active="+active+" GPA="+calculateGPA();
    }

    public List<String> getEnrolledCourses() {
        return enrolledCourses;
    }
}