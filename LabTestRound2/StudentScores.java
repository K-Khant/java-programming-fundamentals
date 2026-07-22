package LabTestRound2;

import java.util.Scanner;

public class StudentScores {

    // Method to calculate average score for a student
    public static double calculateAverage(int[] scores) {
        int sum = 0;
        for (int score : scores) {
            sum += score;
        }
        return (double) sum / scores.length;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int students = 3;
        int subjects = 4;
        int[][] scores = new int[students][subjects];

        // Input scores
        for (int i = 0; i < students; i++) {
            System.out.println("Enter scores for student " + (i + 1) + ":");
            for (int j = 0; j < subjects; j++) {
                System.out.print("Subject " + (j + 1) + ": ");
                scores[i][j] = input.nextInt();
            }
        }

        // Calculate and display average for each student
        for (int i = 0; i < students; i++) {
            double avg = calculateAverage(scores[i]);
            System.out.println("Average score of student " + (i + 1) + ": " + avg);
        }

        input.close();
    }
}
