package edu.ccrm.service;
import edu.ccrm.domain.*;
import java.util.*;
public class EnrollmentService {
    private final DataStore ds=DataStore.getInstance();
    public Enrollment enroll(String sid,String code){
        Student s=ds.getStudent(sid); Course c=ds.getCourse(code);
        if(s==null||c==null) throw new IllegalArgumentException("Not found");
        s.enrollCourse(code);
        Enrollment e=new Enrollment(sid,code);
        ds.addEnrollment(e); return e;
    }
    public List<Enrollment> listByStudent(String sid){
        List<Enrollment> out=new ArrayList<>();
        for(Enrollment e:ds.getEnrollments())
            if(e.getStudentId().equals(sid)) out.add(e);
        return out;
    }
}