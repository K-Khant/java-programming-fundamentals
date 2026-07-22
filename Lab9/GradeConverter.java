package Lab9;

import java.util.Scanner;

public class GradeConverter {

    public static String toGrade(int score) {
        if (score >= 90 && score <= 100) {
            return "A";
        } else if (score >= 80 && score < 90) {
            return "B";
        } else if (score >= 70 && score < 80) {
            return "C";
        } else if (score >= 60 && score < 70) {
            return "D";
        } else if (score >= 0 && score < 60) {
            return "F";
        } else {
            return "Invalid score";
        }
    }

    public static double toGPA(String letterGrade) {
        switch (letterGrade) {
            case "A":
                return 4.0;
            case "B":
                return 3.0;
            case "C":
                return 2.0;
            case "D":
                return 1.0;
            case "F":
                return 0.0;
            default:
                return -1.0;
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter subject name:");
        String subject = input.nextLine();

        System.out.println("Enter subject credits:");
        int credits = input.nextInt();

        System.out.println("Enter numeric score:");
        int score = input.nextInt();

        String Grade = toGrade(score);
        double gpa = toGPA(Grade);

        System.out.println("Subject: " + subject);
        System.out.println("Credits: " + credits);
        System.out.println("Score: " + score);
        System.out.println("Grade: " + Grade);
        System.out.println("GPA: " + gpa);

        input.close();
    }
}
