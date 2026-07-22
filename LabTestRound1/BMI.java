package LabTestRound1;

import java.util.Scanner;

public class BMI {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter your Weight in Kilograms.");
        double weight = input.nextDouble();

        System.out.println("Enter your Height in Meters.");
        double height = input.nextDouble();

        if (weight <= 0 || height <= 0) {
            System.out.println("Invalid Input.");
        }
        else {
        double bmi = weight / (height * height);
        System.out.printf("Your BMI: %.2f bmi\n", bmi);
        
        if (bmi < 18.5) {
            System.out.println("Underweight.");
        } else if (bmi >= 18.5 && bmi < 25) {
            System.out.println("Normal Weight.");
        } else if (bmi >= 25 && bmi < 30) {
            System.out.println("Overweight.");
        } else if (bmi >= 30) {
            System.out.println("Obese.");
        }
    }
        input.close();
    }  
}
