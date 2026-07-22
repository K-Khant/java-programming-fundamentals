package Lab5_2;

import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask first number
        System.out.print("Enter the first number: ");
        double num1 = scanner.nextDouble();

        // Ask operator
        System.out.print("Enter an operator (+, -, *, /): ");
        String opInput = scanner.next();
        char operator = opInput.charAt(0); 

        // Ask second number
        System.out.print("Enter the second number: ");
        double num2 = scanner.nextDouble();

        if (operator == '+') {
            System.out.println("Result: " + (num1 + num2));
        } else if (operator == '-') {
            System.out.println("Result: " + (num1 - num2));
        } else if (operator == '*') {
            System.out.println("Result: " + (num1 * num2));
        } else if (operator == '/') {
            // division by zero
            if (num2 == 0) {
                System.out.println("Error: Cannot divide by zero.");
            } else {
                System.out.println("Result: " + (num1 / num2));
            }
        } else {
            System.out.println("Error: Invalid operator.");
        }
        scanner.close();
    }
}
