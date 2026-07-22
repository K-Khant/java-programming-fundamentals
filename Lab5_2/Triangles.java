package Lab5_2;

import java.util.Scanner;

public class Triangles {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input sides
        System.out.print("Enter length of side 1: ");
        double a = scanner.nextDouble();
        System.out.print("Enter length of side 2: ");
        double b = scanner.nextDouble();
        System.out.print("Enter length of side 3: ");
        double c = scanner.nextDouble();

        // Check triangle validity
        if ((a + b > c) && (a + c > b) && (b + c > a)) {
            // Classify the triangle
            if (a == b && b == c) {
                System.out.println("The sides form an Equilateral triangle.");
            } else if (a == b || a == c || b == c) {
                System.out.println("The sides form an Isosceles triangle.");
            } else {
                System.out.println("The sides form a Scalene triangle.");
            }
        } else {
            System.out.println("These sides cannot form a valid triangle.");
        }
        scanner.close();
    }
}
        