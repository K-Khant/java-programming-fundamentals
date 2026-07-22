package LabTestRound1;

import java.util.Scanner;

public class Sorting {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter 1st num:");
        int num1 = input.nextInt();
        System.out.println("Enter 2nd num:");
        int num2 = input.nextInt();
        System.out.println("Enter 3rd num:");
        int num3 = input.nextInt();

        if (num1 >= num2 && num1 >= num3) {
            if (num2 >= num3) {
                System.out.println("Order: "+num1+","+num2+","+num3);
            } else {
                System.out.println("Order: "+num1+","+num3+","+num2);
            }
        } else if (num2 >= num1 && num2 >= num3) {
            if (num1 >= num3) {
                System.out.println("Order: "+num2+","+num1+","+num3);
            } else {
                System.out.println("Order: "+num2+","+num3+","+num1);
            }
        } else {
            if (num2 >= num3) {
                System.out.println("Order: "+num3+","+num2+","+num1);
            } else {
                System.out.println("Order: "+num3+","+num1+","+num2);
            }
        }
        input.close();
    }
}
