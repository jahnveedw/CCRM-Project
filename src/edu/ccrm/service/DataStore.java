package edu.ccrm.service;
import edu.ccrm.domain.*;
import java.util.*;
public class DataStore {
    private static DataStore instance;
    private final Map<String,Student> students=new HashMap<>();
    private final Map<String,Course> courses=new HashMap<>();
    private final List<Enrollment> enrollments=new ArrayList<>();
    private DataStore(){}
    public static DataStore getInstance(){
        if(instance==null) instance=new DataStore();
        return instance;
    }
    public void addStudent(Student s){students.put(s.getId(),s);}
    public Collection<Student> getStudents(){return students.values();}
    public Student getStudent(String id){return students.get(id);}
    public void addCourse(Course c){courses.put(c.getCode(),c);}
    public Collection<Course> getCourses(){return courses.values();}
    public Course getCourse(String code){return courses.get(code);}
    public void addEnrollment(Enrollment e){enrollments.add(e);}
    public List<Enrollment> getEnrollments(){return enrollments;}
}