package LabTestRound1;

import java.util.Scanner;

public class Temperature {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("To convert celsius to fahrenheit. Press 'f'.");
        System.out.println("To convert fahrenheit to celsius. Press 'c'.");
        System.out.print("Choose one: ");
        char user = input.next().toUpperCase().charAt(0);

        
        switch (user) {
            case 'F':
                System.out.println("Enter Celsius: ");
                double celsius = input.nextDouble();
                double fahrenheit = (celsius * 9 /5) + 32;
                System.out.printf("Fahrenheit: %.2f\n", fahrenheit);
                break;

            case 'C':
                System.out.println("Enter Fah: ");
                double fa = input.nextDouble();
                double ce = (fa - 32) * 5/9;
                System.out.printf("Celsius: %.2f\n", ce);
                break;
        
            default:
                System.out.println("Invalid Input.");
                break;
        }



        input.close();
    }
}
