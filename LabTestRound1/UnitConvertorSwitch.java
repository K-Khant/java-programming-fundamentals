package LabTestRound1;

import java.util.Scanner;

public class UnitConvertorSwitch {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("1.Kilogram to Pounds\n2.Pounds to Kilograms\n3.Kilometers to Miles\n4.Miles to Kilometers\nChoose 1-4.");
        int choice = input.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Enter Kilograms.");
                double kilogram = input.nextDouble();
                double result1 = kilogram * 2.20462;
                System.out.printf("Result: %.2f pounds", result1);
            break;

            case 2:
                System.out.println("Enter Pounds.");
                double pounds = input.nextDouble();
                double result2 = pounds / 2.20462;
                System.out.printf("Result : %.2f kilograms", result2);
            break;

            case 3:
                System.out.println("Enter Kilometers.");
                double kilometer = input.nextDouble();
                double result3 = kilometer * 0.6213;
                System.out.printf("Result: %.2f miles", result3);
            break;

            case 4:
                System.out.println("Enter Miles.");
                double miles = input.nextDouble();
                double result4 = miles / 0.6213;
                System.out.printf("Result: %.2f kilometers", result4);
            break;
                
            default:
                System.out.println("Invalid Input.");
            break;
        }
        input.close();
    }
}
