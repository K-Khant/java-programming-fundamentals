package Assignments.Lab11;

import java.util.Random;

public class StudentGrades {
    public static void main(String[] args) {
        final int numbers = 100;
        int[] scores = new int[numbers];

        int countA = 0, countB = 0, countC = 0, countD = 0, countF = 0;

        Random rand = new Random();

        for (int i = 0; i < numbers; i++) {
            scores[i] = rand.nextInt(101);

            if (scores[i] >= 80) {
                countA++;
            } else if (scores[i] >= 70) {
                countB++;
            } else if (scores[i] >= 60) {
                countC++;
            } else if (scores[i] >= 50) {
                countD++;
            } else {
                countF++;
            }
        }
        
        System.out.println("Number of students with grade A: " + countA);
        System.out.println("Number of students with grade B: " + countB);
        System.out.println("Number of students with grade C: " + countC);
        System.out.println("Number of students with grade D: " + countD);
        System.out.println("Number of students with grade F: " + countF);
        System.out.println("Total Number of students       : " + numbers);
    }
}
