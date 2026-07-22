package Lab9;

import java.util.Scanner;

public class GradeCalculator {

    public static String toGrade(int score) {
        if (score >= 90 && score <= 100) {
            return "A";
        } else if (score >= 80 && score <= 89) {
            return "B";
        } else if (score >= 70 && score <= 79) {
            return "C";
        } else if (score >= 60 && score <= 69) {
            return "D";
        } else if (score >= 0 && score <= 59) {
            return "F";
        } else {
            return "Invalid Score";
        }
    }

    public static double toGPA(int score) {
        if (score >= 90 && score <= 100) {
            return 4.0;
        } else if (score >= 80 && score <= 89) {
            return 3.0;
        } else if (score >= 70 && score <= 79) {
            return 2.0;
        } else if (score >= 60 && score <= 69) {
            return 1.0;
        } else if (score >= 0 && score <= 59) {
            return 0.0;
        } else {
            return -1.0;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int totalCredits = 0;
        double totalGpa = 0.0;

        while (true) {
            System.out.print("\nEnter the subject name: ");
            String subject = sc.nextLine();

            System.out.print("Enter subject credits: ");
            int credits = sc.nextInt();

            System.out.print("Enter the numerical score: ");
            int score = sc.nextInt();
            sc.nextLine();

            String grade = toGrade(score);
            double gpa = toGPA(score);

            System.out.println("\nSubject: " + subject + " | Grade: " + grade + " | GPA: " + gpa);

            if (gpa != -1.0) {
                totalCredits += credits;
                totalGpa += gpa * credits;
            }

            System.out.print("Add another subject? (yes/no): ");
            String choice = sc.nextLine().toLowerCase();
            if (choice.equals("no")) {
                break;
            }
        }

        System.out.println("Calculating final GPA...");
        System.out.println("Total Credits: " + totalCredits);

        if (totalCredits > 0) {
            double finalGpa = totalGpa / totalCredits;
            System.out.printf("Your final GPA is: %.2f\n", finalGpa);
        } else {
            System.out.println("No valid subjects entered.");
        }

        sc.close();
    }
}
