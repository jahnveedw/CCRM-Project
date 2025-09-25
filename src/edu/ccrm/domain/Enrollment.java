package edu.ccrm.domain;
import java.time.LocalDate;
public class Enrollment {
    private final String studentId;
    private final String courseCode;
    private final LocalDate date=LocalDate.now();
    private Grade grade;
    public Enrollment(String sid,String cc){studentId=sid;courseCode=cc;}
    public String getStudentId(){return studentId;}
    public String getCourseCode(){return courseCode;}
    public void setGrade(Grade g){grade=g;}
    public Grade getGrade(){return grade;}
    @Override public String toString(){
        return "Enrollment["+studentId+"->"+courseCode+" grade="+grade+" date="+date+"]";
    }
}