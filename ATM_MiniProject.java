
package com.mycompany.hashim.java.p1;
import java.util.Scanner;
public class ATM_MiniProject {
     public static void main(String[] args) {
         
        Scanner sc = new Scanner(System.in);

        final int PIN = 1234;  // predefined PIN
        int balance = 0;       // TO KEEP DEFAULT BALANCE ZERO
        boolean loggedIn = false;

        // For Login attempts (3 tries only)
        for (int i = 3; i > 0; i--) {
            System.out.print("Enter PIN: ");
            int enteredPin = sc.nextInt();

            if (enteredPin == PIN) {
                System.out.println("Login successful!");
                loggedIn = true;
                break;
            } else {
                if (i - 1 == 0) {
                    System.out.println("Wrong PIN! Account locked.");
                } else {
                    System.out.println("Wrong PIN! Attempts left: " + (i - 1));
                }
            }
        }
        // ATM Menu after login
        if (loggedIn) {
            while (true) {
                System.out.println("\n==== ATM Menu ====");
                System.out.println("1) Deposit");
                System.out.println("2) Withdraw");
                System.out.println("3) Check Balance");
                System.out.println("4) Exit");
                System.out.print("Choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Enter amount to deposit: ");
                        int dep = sc.nextInt();
                        balance = deposit(balance, dep);
                        break;
                    case 2:
                        System.out.print("Enter amount to withdraw: ");
                        int with = sc.nextInt();
                        balance = withdraw(balance, with);
                        break;
                    case 3:
                        checkBalance(balance);
                        break;
                    case 4:
                        System.out.println("Thank you for using the ATM. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice! Try again.");
                        continue;
                }

                if (choice == 4) {
                    break;
                }
            }
        }

        sc.close();
    }
    // Deposit method
    public static int deposit(int balance, int amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful. New balance: " + balance);
        } else {
            System.out.println("Invalid amount! Try again.");
        }
        return balance;
    }
    // Withdraw method
    public static int withdraw(int balance, int amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount! Try again.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful. New balance: " + balance);
        }
        return balance;
    }
    // Check balance method
    public static void checkBalance(int balance) {
        System.out.println("Your balance is: " + balance);
    }
}
