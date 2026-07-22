package Lab7;

import java.util.Scanner;

public class FindingHighScore {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numStudents = scanner.nextInt();
        scanner.nextLine();

        String topStudent = "";
        double highestScore = -1;

        int count = 0; 

        while (count < numStudents) {
            System.out.print("Enter student name: ");
            String name = scanner.nextLine();

            System.out.print("Enter student score: ");
            double score = scanner.nextDouble();
            scanner.nextLine();

            if (score > highestScore) {
                highestScore = score;
                topStudent = name;
            }

            count++;
        }

        System.out.println("Highest score: " + topStudent + " (" + highestScore + ")");
        scanner.close();
    }
}
