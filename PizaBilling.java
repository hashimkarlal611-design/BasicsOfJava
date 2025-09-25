
package com.mycompany.hashim.java.p1;
import java.util.Scanner;
public class PizaBilling {
     public static void main(String[] args) {
         
         Scanner sc= new Scanner(System.in);
           int price = 0;
           String size = "";
           
            while (true) {
        System.out.print("Enter pizza size (small, medium, large): ");
        size = sc.nextLine().toLowerCase();
        
        // Set base price using switch
        switch (size) {
            case "small":
                price = 100;
              break;
            case "medium":
                price = 200;
               break;
            case "large":
                price = 300;
               break;
            default:
            System.out.println("Invalid size. Please enter small, medium, or large.");
            continue;
        }
        break;
            }
          // Ask for pepperoni and store in boolean
        System.out.print("Do you want pepperoni? (yes/no): ");
        String pepperoniInput = sc.nextLine().toLowerCase();
        boolean addPepperoni = pepperoniInput.equals("yes");
        
          // Ask for extra cheese and store in boolean
        System.out.print("Do you want extra cheese? (yes/no): ");
        String cheeseInput = sc.nextLine().toLowerCase();
        boolean addCheese = cheeseInput.equals("yes");
        
         // Add cost of pepperoni
        if (addPepperoni) {
            if (size.equals("small")) {
                price += 30;
            } else {
                price += 50;
            }
        }
        // Add cost of extra cheese
        if (addCheese) {
            price += 20;
        }
        // Final bill
        System.out.println("Final Bill: Rs. " + price);
     }
}
