package com.college.model;
import com.college.service.Student;
public class Course extends Student {
    private int courseCode;
    private String title;
    private double courseFee;

    public Course(){

    }

    public Course(int courseCode, String title , double courseFee){
        this.courseCode=courseCode;
        this.title=title;
        this.courseFee=courseFee;
    }

    public void setCourseCode(int courseCode){
        this.courseCode=courseCode;
    }
    public int getCourseCode(){
        return courseCode;
    }

    public void setTitle(String title){
        this.title=title;
    }
    public String getTitel(){
        return title;
    }

    public void setCourseFee(double coursFee){
        this.courseFee=coursFee;
    }
    public double getCourseFee(){
        return courseFee;
    }

    //calculate discount 
    public void calculateDiscountedFee(double courseFee , int discountPercent, String department ){
        double discountedFee;
        if(department.equals("IT")){
            discountedFee=courseFee*0.10;
            double finalprice = courseFee-discountedFee;
            System.out.println("this is the final price after discount "+finalprice);
        }else{
            System.out.println("No discount.!!!");
        }
    }
}
