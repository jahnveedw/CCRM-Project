package edu.ccrm.service;
import edu.ccrm.domain.*;
import java.util.*;
public class StudentService {
    private final DataStore ds=DataStore.getInstance();
    public Student create(String reg,String name,String email){
        String id=UUID.randomUUID().toString();
        Student s=new Student(id,reg,name,email);
        ds.addStudent(s); return s;
    }
    public Collection<Student> list(){return ds.getStudents();}
}