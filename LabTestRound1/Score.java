package LabTestRound1;

import java.util.Scanner;

public class Score {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your score.");
        int score = input.nextInt();

        if (score >= 90 && score <=100) {
            System.out.println("A"); // A
        }

        else if (score >= 80 && score <=89) {
            System.out.println("B"); // B
        }

        else if (score >= 70 && score <=79) {
            System.out.println("C"); // C
        }

        else if (score >= 60 && score <=69) {
            System.out.println("D"); // D
        }

        else if (score >= 0 && score <=59) {
            System.out.println("F"); // F
        }

        else 
            System.out.println("Invalid input.");
    
        input.close();
    }
}
