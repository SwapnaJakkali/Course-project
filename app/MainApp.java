package com.college.app;
import com.college.model.*;
import com.college.service.Student;
import java.util.Scanner;
public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Course course = new Course(28,"IT",2000);
        
        

        System.out.println("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.println("Enter Age : ");
        int age = sc.nextInt();
        System.out.println("Enter Contact Number : ");
        long contactNumber=sc.nextLong();
        System.out.println("Enter Student Id: ");
        int studentId=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Department:");
        String department=sc.nextLine();
        System.out.println("Enter Course Name : ");
        String courseName=sc.nextLine();
        System.out.println("Enter Course Fee: ");
        double courseFee= sc.nextDouble();
        System.out.println("enter discountPersent");
        int discountPercent=sc.nextInt();
        
        
        System.out.println("=====Student Details======");

        Person person=new Person(name, age, contactNumber);
        Student student = new Student(studentId,department,courseName);

        student.display();
        course.calculateDiscountedFee(courseFee , discountPercent, department );
        sc.close();
    }
}
