package Assignments.Lab11;

import java.util.Scanner;

public class AnalyzeNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of items: ");
        int n = input.nextInt();

        double[] numbers = new double[n];
        double sum = 0;

        System.out.print("Enter the numbers: ");
        for (int i = 0; i < n; i++) {
            numbers[i] = input.nextDouble();
            sum += numbers[i];
        }

        double average = sum / n;

        int count = 0;
        for (int i = 0; i < n; i++)
            if (numbers[i] > average)
                count++;
        System.out.println("\nSum:    " + sum);
        System.out.println("Average:  " + average);
        System.out.println("Number of elements above the average:   " + count);

        System.out.print("\nAll numbers: ");
        for (double num : numbers) {
            System.out.print(num + " ");
        }

        System.out.print("\nNumbers above average: ");
        for (double num : numbers) {
            if (num > average) {
                System.out.print(num + " ");
            }
        }

        double max = numbers[0];
        double min = numbers[0];
        for (double num : numbers) {
            if (num > max) max = num;
            if (num < min) min = num;
        }

        System.out.println("\nMaximum: " + max);
        System.out.println("Minimum: " + min);

        input.close();
    }
}
