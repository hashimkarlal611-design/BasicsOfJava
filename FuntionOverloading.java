
package com.mycompany.oop.java.pratic;
class Students{
    String name;
    int age;
    public void info(String name){
        System.out.println("name:"+name);
    }
    public void info(int age){
        System.out.println("age:"+age);
    }
    public void info(String name,int age){
        System.out.println("name: "+name+"   age: "+age);
    }
    
}
public class FuntionOverloading{
    public static void main(String[] args) {
        Students s1=new Students();
        s1.name="hashim";
        s1.age=20;
        
        s1.info(s1.name);
        s1.info(s1.age);
        s1.info(s1.name, s1.age);
    }
}
