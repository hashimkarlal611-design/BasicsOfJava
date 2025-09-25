
package com.mycompany.hashim.java.p1;
import java.util.Scanner;

class SplitBill {
    double totalBill;  
    int people;      
    //Method to enter and confirm the bill
    double enterBill(double billAmount) {
        totalBill = billAmount;  
        return totalBill;     
    }

    //Method to split the bill
    void splitBill() {
        if (people > 0) {
            double amountPerPerson = totalBill / people;
            System.out.println("Total Bill = " + totalBill);
            System.out.println("Each person pays = " + amountPerPerson);
        } else {
            System.out.println("Number of people must be greater than 0!");
        }
    }
}
public class splitBillCalculator {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total restaurant bill: ");
        double billAmount = sc.nextDouble();

        System.out.print("Enter number of people: ");
        int people = sc.nextInt();

        // create object
        SplitBill sb = new SplitBill();

        sb.enterBill(billAmount);
        // store people count
        sb.people = people;
        
        sb.splitBill();

        sc.close();
    }
}

