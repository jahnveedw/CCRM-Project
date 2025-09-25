package edu.ccrm.service;
import edu.ccrm.domain.*;
import java.util.*;
public class CourseService {
    private final DataStore ds=DataStore.getInstance();
    public Course create(String code,String title,int credits,String dept){
        Course c=new Course(code,title,credits,dept);
        ds.addCourse(c); return c;
    }
    public Collection<Course> list(){return ds.getCourses();}
}