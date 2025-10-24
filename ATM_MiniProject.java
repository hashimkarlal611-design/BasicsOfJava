
package com.mycompany.hashim.java.p1;
import java.util.Scanner;

public class ATM_MiniProject {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int PIN = 0;         
        int balance = 0;      
        boolean loggedIn = false;

        while (true) {
            System.out.print("Set your PIN (numbers only): ");
            String input = sc.next();

            if (!input.matches("[0-9]+")) { // one or more digits only
                System.out.println("Invalid input! Enter numbers 0–9 only.");
                continue;
            }
            PIN = Integer.parseInt(input); // convert to integer
            System.out.println("PIN set successfully!");
            break;
        }

        // For Login attempts (3 tries only)
        for (int i = 3; i > 0; i--) {
            System.out.print("Enter PIN: ");
            String input = sc.next();

            if (!input.matches("[0-9]+")) { // must be numeric
                System.out.println("Invalid input! Please enter numbers 0–9 only.");
                i++; // don’t reduce attempts for invalid input
                continue;
            }

            int enteredPin = Integer.parseInt(input);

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
