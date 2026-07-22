package Assignments.Lab71;

import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("1 Add");
            System.out.println("2 Subtract");
            System.out.println("3 Multiply");
            System.out.println("4 Divide");
            System.out.println("5 Exit");
            System.out.print("Choose (1-5): ");
            
            choice = input.nextInt();

            if (choice >= 1 && choice <= 4) {
            
                System.out.print("Enter 1st number: ");
                int num1 = input.nextInt();
                System.out.print("Enter 2nd number: ");
                int num2 = input.nextInt();

                switch (choice) {
                    case 1:
                        System.out.println("Answer: " + (num1 + num2));
                        break;
                    case 2:
                        System.out.println("Answer: " + (num1 - num2));
                        break;
                    case 3:
                        System.out.println("Answer: " + (num1 * num2));
                        break;
                    case 4:
                        if (num2 != 0) {
                            System.out.println("Answer: " + (num1 / num2));
                        } else {
                            System.out.println("Division by zero is not allowed.");
                        }
                        break;
                }
            } else if (choice != 5) {
                System.out.println("Invalid. Choose between 1 and 4.");
            }

        } while (choice != 5);

        System.out.println("End.");
        input.close();
    }
}
