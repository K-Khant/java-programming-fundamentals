package LabTestRound1;

import java.util.Scanner;

public class Sort {
    public static void main (String[] args) {
        Scanner input = new Scanner (System.in);

        System.out.print("Enter first number:");
        int first = input.nextInt();

        System.out.print("Enter second number:");
        int second = input.nextInt();

        System.out.print("Enter third number:");
        int third = input.nextInt();

        if (first == second && second == third) {
            System.out.println("All numbers are equal.");
        }
        else {
        int max, mid, min;

        if (first >= second && first >= third) {
            max = first;
            if (second >= third) {
                mid = second;
                min = third;
            } else {
                mid = third;
                min = second;
            }
        }

        else if (second >= first && second >= third) {
            max = second;
            if (first >= third) {
                mid = first;
                min = third;
            }
            else {
                mid = third;
                min = first;
            }
        }

        else {
            max = third;
            if (first >= second) {
                mid = first;
                min = second;
            }
            else {
                mid = second;
                min = first;
            }
        }
        System.out.println("Descending Order: "+ max + ","+ mid +","+ min);
        System.out.println("Ascending Order: "+ min + ","+ mid +","+ max);
    }

        input.close();
    }
}
