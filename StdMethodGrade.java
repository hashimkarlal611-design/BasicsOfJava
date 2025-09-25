
package com.mycompany.hashim.java.p1;
import java.util.Scanner;

class Student{
   
    void totalmarks(int m1,int m2,int m3){
        int total=m1+m2+m3;
        System.out.println("total marks : "+total);
        double avg=average(total);
        System.out.println("average marks : "+avg);
         char g = grade(avg);                
        System.out.println("Grade: " + g);
    }
    double average(int total){
        return total/3;
    }
     char grade(double avg) {
        if (avg >= 85) {
            return 'A';
        } else if (avg >= 70) {
            return 'B';
        } else if (avg >= 50) {
            return 'C';
        } else {
            return 'F';
        }
     }
}

public class StdMethodGrade {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        System.out.println("enter the marks of subject 1:");
        int m1=sc.nextInt();
        System.out.println("enter the marks of subject 2:");
        int m2=sc.nextInt();
        System.out.println("enter the marks of subject 3:");
        int m3=sc.nextInt();
        
        Student s1=new Student();
        s1.totalmarks(m1, m2, m3); 
    }
}
