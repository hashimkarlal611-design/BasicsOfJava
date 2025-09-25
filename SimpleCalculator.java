package com.mycompany.hashim.java.p1;

import java.util.Scanner;

public class SimpleCalculator {
     public static void main(String[] args) {
     
         Scanner sc= new Scanner(System.in);
         System.out.println("Enter the value of a:");
         Float a=sc.nextFloat();
         System.out.println("Enter the value of b:");
         Float b=sc.nextFloat();
          
        System.out.println("Enter an operator (+, -, *, /):");
        char operator = sc.next().charAt(0);
        
        Float result; 
         
         switch(operator){
             
             case'+':
                 result=a+b;
         System.out.println("sum:"+result);
         break;
        
            case'-':
                 result=a-b;
         System.out.println("difference:"+result);
         break;
         
            case'*':
                 result=a*b;
         System.out.println("multiply:"+result);
         break;
         
            case'/':
                  result=a/b;
         System.out.println("divide:"+result);
         break;
         
            default:
                System.out.println("operation not possible!");
         }
         
         
  }
}
