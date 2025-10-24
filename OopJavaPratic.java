

package com.mycompany.oop.java.pratic;
//import java.util.Scanner;
/*class Pen{
    String color;
    String type;
    
    public void write(){
        System.out.println("write something");
    }
    public void display(){
            System.out.println("color:"+this.color);
            System.out.println("type"+this.type);
}
}*/
    class Student{
        String name;
        String age;
        
        public void info(){
            System.out.println(this.name);
            System.out.println(this.age);
        
    }
        Student(){
            System.out.println("constructure called");
        }
    }

public class OopJavaPratic {

    public static void main(String[] args) {
       /*  pen p1=new pen();
        pen p2=new pen();
        Scanner sc =new Scanner(System.in);
         
       p1.color="blue";
        p1.type="gell pen";
        p2.color="black";
        p2.type="ball point";
        System.out.println("enter color:");
        p1.color=sc.nextLine();
        System.out.println("enter type:");
        p1.type=sc.nextLine();
        
        System.out.println("enter color:");
        p2.color=sc.nextLine();
        System.out.println("enter type:");
        p2.type= sc.nextLine();
        
        System.out.println("\n--- Pen 1 Details ---");
        p1.write();
        p1.display();

        System.out.println("\n--- Pen 2 Details ---");
        p2.write();
        p2.display();*/
        Student s1=new Student();
        s1.name="hashim";
        s1.age="20";
        s1.info();
      //  sc.close();
    }
}
