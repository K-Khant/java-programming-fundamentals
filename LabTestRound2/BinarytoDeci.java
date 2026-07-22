package LabTestRound2;

import java.util.Scanner;

public class BinarytoDeci {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter Binary number: ");
        long binary = input.nextLong();
        int decimal = 0;
        int power = 0;
        while (binary > 0) {
            long lastDigit = binary % 10;
            decimal += lastDigit * Math.pow(2, power);
            binary = binary / 10;
            power++;
        }

        System.out.println("Decimal: " + decimal);
        input.close();
    }
}
