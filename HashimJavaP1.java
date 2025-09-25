
package com.mycompany.hashim.java.p1;

import java.util.Scanner;

public class HashimJavaP1 {

    public static void main(String[] args) {
        System.out.println("Enter your details");
        
        Scanner sc=new Scanner(System.in);
        
        System.out.println("Enter your name:");
        String name = sc.nextLine();
        
        System.out.println("Enter your age:");
        int age = sc.nextInt();
        sc.nextLine();
        
        System.out.println("Enter your city:");
        String city= sc.nextLine();
        
        System.out.println("< your details are as follows >");
        System.out.println("name:"+name);
        System.out.println("age:"+age);
        System.out.println("city:"+city);
        
        
        
    }
}
