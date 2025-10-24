
package com.mycompany.hashim.java.p1;
import java.util.Scanner;

class Book {
    private int bookId;
    private int pages;
    private double price;

    public void get() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Book ID: ");
        bookId = sc.nextInt();

        System.out.print("Enter number of Pages: ");
        pages = sc.nextInt();

        System.out.print("Enter Price: ");
        price = sc.nextDouble();
    }

    public void show() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Pages: " + pages);
        System.out.println("Price: " + price);
    }

    public void set(int bId, int pg, double pr) {
        bookId = bId;
        pages = pg;
        price = pr;
    }

    // Method to return the price
    public double getPrice() {
        return price;
    }
}
public class Book_Id {
     public static void main(String[] args) {
        Book b1 = new Book();

        // Using get() to input values
        b1.get();
        System.out.println("\nBook details (via get()):");
        b1.show();

        // Using set() to assign values directly
        b1.set(101, 250, 499.99);
        System.out.println("\nBook details (via set()):");
        b1.show();

        // Using getPrice() method
        System.out.println("\nPrice of the book: " + b1.getPrice());
    }
}

