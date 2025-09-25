
package com.mycompany.hashim.java.p1;
import java.util.Scanner;

class PasswordChecker {
    // Method to check password strength
    void checkPassword(String password) {
        //For Too short
        if (password.length() < 6) {
            System.out.println("Too Short");
            return; // stop here
        }

        boolean hasLetter = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        // Check each character
        for (char ch : password.toCharArray()) {
            if (Character.isLetter(ch)) {
                hasLetter = true;
            } else if (Character.isDigit(ch)) {
                hasDigit = true;
            } else if ("!@#$%^&*".indexOf(ch) != -1) {
                hasSpecial = true;
            }
        }

        // Rule 2: Weak (6–10, only letters OR only digits)
        if (password.length() >= 6 && password.length() <= 10) {
            if ((hasLetter && !hasDigit && !hasSpecial) || 
                (!hasLetter && hasDigit && !hasSpecial)) {
                System.out.println("Weak");
            } 
            // Rule 3: Medium (6–10, contains both letters and digits)
            else if (hasLetter && hasDigit) {
                System.out.println("Medium");
            } 
            else {
                System.out.println("Weak");
            }
            return;
        }

        // Rule 4: Strong (length > 10, contains letter + digit + special)
        if (password.length() > 10 && hasLetter && hasDigit && hasSpecial) {
            System.out.println("Strong");
        } else {
            System.out.println("Medium"); // fallback if >10 but missing special
        }
    }
}
public class PasswordStrength {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a password: ");
        String password = sc.nextLine();

        // Create object
        PasswordChecker checker = new PasswordChecker();

        // Check strength
        checker.checkPassword(password);

        sc.close();
    }
}

