package edu.ccrm.domain;
import java.util.Objects;
public class Course {
    private final String code;
    private final String title;
    private final int credits;
    private final String dept;
    public Course(String code,String title,int credits,String dept){
        this.code=Objects.requireNonNull(code);
        this.title=Objects.requireNonNull(title);
        this.credits=credits;
        this.dept=dept;
    }
    public String getCode(){return code;}
    public String getTitle(){return title;}
    public int getCredits(){return credits;}
    public String getDept(){return dept;}
    @Override public String toString(){
        return "Course["+code+":"+title+" ("+credits+"cr) dept="+dept+"]";
    }
}