
package com.mycompany.oop.java.pratic;
class shapes{
    String color;
}
class triangle extends shapes{
    
}

public class InheritanceBasic {
    public static void main(String[] args) {
        triangle t1=new triangle();
        t1.color="red";
        System.out.println("color:"+t1.color);
    }
}
