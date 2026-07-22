package LabTestRound2;

import java.util.Scanner;

public class PassingStudents {

    public static int CountPassing(int[] grades) {
        int count = 0;
        for (int i = 0; i < grades.length; i++) {
            if (grades[i] >= 60) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] grades = new int[5];
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < grades.length; i++) {
            System.out.print("Enter your Grade: ");
            grades[i] = scanner.nextInt();
        }

        int passingCount = CountPassing(grades);
        System.out.println("Number of students who passed: " + passingCount);

        scanner.close();
    }
}
