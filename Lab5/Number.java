package Lab5;

import java.util.Scanner;

public class Number {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print ("Enter 1st Number: " );
        int no1 = input.nextInt();

        System.out.print ("Enter 2nd Number: ");
        int no2 = input.nextInt();

        if (no1 > no2)
        System.out.print ("The first numeber is greater than the second.");

        else if (no2 > no1) 
        System.out.print ("The first number is not grater than the second.");

        else
        System.out.print ("These two numbers are equal.");

        input.close();
    }
}
