package Lab9;

import java.util.Scanner;

public class DistanceCalculator {

    public static double distance(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow(x1 - x2, 2) + Math.pow(y1 - y2, 2));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Distance Between Two Points Calculator");

        // Input first point
        System.out.print("Enter x1: ");
        double x1 = input.nextDouble();
        System.out.print("Enter y1: ");
        double y1 = input.nextDouble();

        System.out.print("Enter x2: ");
        double x2 = input.nextDouble();
        System.out.print("Enter y2: ");
        double y2 = input.nextDouble();

        double result = distance(x1, y1, x2, y2);

        System.out.printf("The distance between two points is: %.4f%n", result);

        input.close();
    }
}
