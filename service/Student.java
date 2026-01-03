package com.college.service;
import com.college.model.Person;
public class Student extends Person {
    private int studentId;
    private String department;
    private String courseName;

    public Student(){
        
    }

    public Student(int studentId , String department , String courseName){
       
        this.studentId=studentId;
        this.department=department;
        this.courseName=courseName;
    }

    public void setStudentId(int id){
        this.studentId=id;
    }
    public int getStudentId(){
        return studentId;
    }

    public void setDepartment(String department){
        this.department=department;
    }
    public String getDepartment(){
        return department;
    }

    public void setCourseName(String courseName){
        this.courseName=courseName;
    }
    public String getCourseName(){
        return courseName;
    }


    public void display(){
        System.out.println("studentId is : "+studentId);
        System.out.println("student department is : "+department);
        System.out.println("student course name is : "+courseName);
    }

}
