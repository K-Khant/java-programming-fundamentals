package LabTestRound2;

import java.util.Scanner;

public class Passing {
    public static int CountPassing (int[] grades){
        int count=0;
        for (int grade : grades) {
            if (grade >= 60) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter number of students: ");
        int num = input.nextInt();
        int[] grades = new int[num];

        for (int i = 0; i < grades.length; i++) {
            System.out.println("Enter your score: ");
            grades[i] = input.nextInt();
        }

        // for (int grade : grades) {
        //     System.out.println("Enter your score: ");
        //     grade = input.nextInt();
        // }

        int Passing = CountPassing(grades);
        System.out.println("Number of students who passed " + Passing + " students");
        input.close();
    }
}
