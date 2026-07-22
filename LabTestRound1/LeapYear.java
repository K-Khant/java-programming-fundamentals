package LabTestRound1;

import java.util.Scanner;

public class LeapYear {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter year.");
        int year = input.nextInt();

        if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
            System.out.println("It is a Leap year.");
        }

        else 
            System.out.println("Its not a Leap year.");
        input.close();
    }
}
