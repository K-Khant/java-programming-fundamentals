package Lab6;

import java.util.Scanner;

public class Score {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Enter student's Final score: ");
        double Finalscore = input.nextDouble();

        System.out.print("Enter student's Midterm score: ");
        double Midtermscore = input.nextDouble();

        System.out.print("Enter student's attendance percentage: ");
        double atten = input.nextDouble();
        

        if (Finalscore > 90 && atten >= 95) {
            System.out.println("Pass with Distinction.");
        } else if (Finalscore > 50) {
            if (Midtermscore > 40 || atten >= 80) {
                System.out.println("Pass.");
            } else {
                System.out.println("Fail.");
            }
        } else {
            System.out.println("Fail.");
        }

        input.close();
    }  
}

