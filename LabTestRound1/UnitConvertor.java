package LabTestRound1;

import java.util.Scanner;

public class UnitConvertor {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("1.Kilogram to Pounds");
        System.out.println("2.Pounds to Kilogram");
        System.out.println("3.Kilometer to Miles");
        System.out.println("4.Miles to Kilometer");
        System.out.println("Choose 1-4");
        int user = input.nextInt();

        if (user == 1) {
            System.out.println("Enter Kilogram to convert.");
            double kilo = input.nextDouble();
            double result = (kilo * 2.20462);
            System.out.println("Result: "+ result +" pounds");
        }

        else if (user == 2) {
            System.out.println("Enter Pounds to convert.");
            double pound = input.nextDouble();
            double result = (pound / 2.20462);
            System.out.println("Result: "+ result +" kilograms");
        }

        else if (user == 3) {
            System.out.println("Enter Kilometers to convert.");
            double meter = input.nextDouble();
            double result = (meter * 0.6213);
            System.out.println("Result: "+ result +" miles");
        }

        else if (user == 4) {
            System.out.println("Enter Miles to convert.");
            double miles = input.nextDouble();
            double result = (miles / 0.6213);
            System.out.println("Result: "+ result +" kilometers");
        }

        else 
            System.out.println("Wrong Input, Choose 1-4.");
        input.close();
    }
}