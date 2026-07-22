package LabTestRound2;

import java.util.Scanner;

public class SimpleCalculator {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int user; // Declare outside the loop

        do {
            System.out.println("\nSimple Calculator");
            System.out.println("Type 1 to Add");
            System.out.println("Type 2 to Subtract");
            System.out.println("Type 3 to Multiply");
            System.out.println("Type 4 to Divide");
            System.out.println("Type 5 to Exit");
            System.out.print("Enter your choice: ");
            user = input.nextInt();

            if (user < 1 || user > 5) {
                System.out.println("Invalid choice. Try again.");
                continue; // skip to next loop iteration
            }

            if (user == 5) {
                System.out.println("Program Exited.");
                break; // exit loop
            }

            System.out.print("Enter 1st number: ");
            int num1 = input.nextInt();

            System.out.print("Enter 2nd number: ");
            int num2 = input.nextInt();

            int result = 0;

            switch (user) {
                case 1:
                    result = num1 + num2;
                    System.out.println("Result: " + result);
                    break;

                case 2:
                    result = num1 - num2;
                    System.out.println("Result: " + result);
                    break;

                case 3:
                    result = num1 * num2;
                    System.out.println("Result: " + result);
                    break;

                case 4:
                    if (num2 == 0) {
                        System.out.println("Error: Cannot divide by zero.");
                    } else {
                        double division = (double) num1 / num2;
                        System.out.println("Result: " + division);
                    }
                    break;
            }

        } while (user != 5);

        input.close();
    }
}
