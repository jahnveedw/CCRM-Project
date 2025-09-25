package edu.ccrm.cli;
import edu.ccrm.domain.*;
import edu.ccrm.service.*;
import java.util.Scanner;
public class Main {
    static StudentService ss=new StudentService();
    static CourseService cs=new CourseService();
    static EnrollmentService es=new EnrollmentService();
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        boolean run=true;

        while(run){
            System.out.println("\n1.Add Student 2.List Students 3.Add Course 4.List Courses 5.Enroll 6.Transcript 0.Exit");
            String ch=sc.nextLine();
            switch(ch){
                case "1" -> {
                    System.out.print("RegNo: ");String reg=sc.nextLine();
                    System.out.print("Name: ");String n=sc.nextLine();
                    System.out.print("Email: ");String em=sc.nextLine();
                    Student s=ss.create(reg,n,em);
                    System.out.println("Created "+s);
                }
                case "2" -> ss.list().forEach(System.out::println);
                case "3" -> {
                    System.out.print("Code: ");String code=sc.nextLine();
                    System.out.print("Title: ");String t=sc.nextLine();
                    System.out.print("Credits: ");int cr=Integer.parseInt(sc.nextLine());
                    System.out.print("Dept: ");String d=sc.nextLine();
                    Course c=cs.create(code,t,cr,d);
                    System.out.println("Created "+c);
                }
                case "4" -> cs.list().forEach(System.out::println);
                case "5" -> {
                    System.out.print("Student ID: ");String sid=sc.nextLine();
                    System.out.print("Course Code: ");String cc=sc.nextLine();
                    Enrollment e=es.enroll(sid,cc);
                    System.out.println("Enrolled "+e);
                }
                case "6" -> {
                    System.out.print("Student ID: ");String stid=sc.nextLine();
                    Student st=DataStore.getInstance().getStudent(stid);
                    if(st==null){System.out.println("Not found");break;}
                    System.out.println("Transcript for "+st.getFullName());
                    for(Enrollment en:es.listByStudent(stid)){
                        System.out.println(en);
                    }
                    System.out.println("GPA="+st.calculateGPA());
                }
                case "0" -> run=false;
                default -> System.out.println("Invalid");
            } 
        }
        sc.close();
    }
}