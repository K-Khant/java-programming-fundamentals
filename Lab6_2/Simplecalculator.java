package Lab6_2;

import java.util.Scanner;

public class Simplecalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter 1st number: ");
        int num1 = input.nextInt();

        System.out.println("Choose operator (+, -, *, /,)");
        char operator = input.next().charAt(0);

        System.out.println("Enter 2nd number: ");
        int num2 = input.nextInt();

        double result;

        switch (operator) {
            case '+':
                result = num1 + num2;
                System.out.println("Result = "+ result);
                break;
            case '-':
                result = num1 - num2;
                System.out.println("Result = "+ result);
                break;
            case '*':
                result = num1 * num2;
                System.out.println("Result ="+ result);
                break;     
            case '/':
                if (num2 == 0) {
                    System.out.println("Error: Division is not allowed.");
                }
                else {
                    result = num1 / num2;
                    System.out.println("Result = "+ result);
                }
                break;
            default:
                System.out.println("Invalid operator.");
                break;
        }
        input.close();
    }
}
