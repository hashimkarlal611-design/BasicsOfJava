
package com.mycompany.hashim.java.p1;
import java.util.Scanner;
public class StudentGradeCalculator {
     public static void main(String[] args) {
         //setting input
         Scanner sc=new Scanner(System.in);
         //taking and storing inputs
          int quiz;
          while(true){
         System.out.println("Enter the marks of quiz(out of 15):");
         quiz=sc.nextInt();
          if(quiz>=0&&quiz<=15){
              break;
          }
          else{
              System.out.println("invalid!!!");
            }
          }
          int assig;
          while(true){
         System.out.println("Enter the marks of assignment(out of 10):");
         assig=sc.nextInt();
         if(assig>=0&&assig<=10){
             break;
         } else{
             System.out.println("invalid!!!");
            }
         }
          int mid;
          while(true){
         System.out.println("Enter the marks of mid (out of 25):");
         mid=sc.nextInt();
         if(mid>=0&&mid<=25){
             break;
         } else{
             System.out.println("invalid!!!");
            }
         }
         int finalExam;
         while(true){
         System.out.println("Enter the marks of final(out of 50)");
         finalExam=sc.nextInt();
         if(finalExam>=0&&finalExam<=50){
             break;
         } else{
             System.out.println("invalid!!!");
          }
         }
         int totalmarks=quiz+assig+mid+finalExam;
         //type casting
         double average=(double)totalmarks/100*100;
        System.out.println("\nTotal marks:"+totalmarks+"/100");
        System.out.println("Average:"+average+"%");
        //grading
        if (average>=85) {
            System.out.println("Grade: A");
        }else if (average >= 70) {
            System.out.println("Grade: B");
        }else if (average >= 50) {
            System.out.println("Grade: C");
        }else {
            System.out.println("Grade: Fail");
        }
     }
}
