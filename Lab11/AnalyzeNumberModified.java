package Assignments.Lab11;

import java.util.Scanner;

public class AnalyzeNumberModified {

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
        for (double num : numbers) {
            if (num > average) {
                count++;
            }
        }

        System.out.println("\nSum: " + sum);
        System.out.println("Average: " + average);
        System.out.println("Number of elements above the average is " + count);

        System.out.print("\nAll numbers: ");
        printArray(numbers);

        System.out.print("\nNumbers above average: ");
        for (double num : numbers) {
            if (num > average) {
                System.out.print(num + " ");
            }
        }

        double max = findMax(numbers);
        double min = findMin(numbers);

        System.out.println("\n\nMaximum: " + max);
        System.out.println("Minimum: " + min);

        input.close();
    }

    public static void printArray(double[] arr) {
        for (double num : arr) {
            System.out.print(num + " ");
        }
    }

    public static double findMax(double[] arr) {
        double max = arr[0];
        for (double num : arr) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }

    public static double findMin(double[] arr) {
        double min = arr[0];
        for (double num : arr) {
            if (num < min) {
                min = num;
            }
        }
        return min;
    }
}
