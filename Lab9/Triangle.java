package Lab9;

import java.util.Scanner;

public class Triangle {

    public static void classifyTriangle(double a, double b, double c) {

        if ((a + b > c) && (a + c > b) && (b + c > a)) {
            if (a == b && b == c) {
                System.out.println("Equilateral triangle.");
            } else if (a == b || b == c || a == c) {
                System.out.println("Isosceles triangle.");
            } else {
                System.out.println("Scalene triangle.");
            }
        } else {
            System.out.println("Invalid triangle.");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter length of side 1: ");
        double side1 = input.nextDouble();
        System.out.print("Enter length of side 2: ");
        double side2 = input.nextDouble();
        System.out.print("Enter length of side 3: ");
        double side3 = input.nextDouble();

        classifyTriangle(side1, side2, side3);

        input.close();
    }
}
