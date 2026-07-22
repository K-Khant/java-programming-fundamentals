package LabTestRound1;
import java.util.Scanner;

public class Range {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter any number: ");
        int num = input.nextInt();

        if (num % 2 == 0) {
            System.out.println("even");
        }
        else {
            System.out.println("odd");
        }

        if (num >= 1 && num <= 50) {
            System.out.println("bet 1 and 50");
        }
        else if (num >= 51 && num <= 100) {
            System.out.println("bet 51 and 100");
        }
        else if (num > 100) {
            System.out.println("great 100");
        }
        else if (num < -50) {
            System.out.println("less -50");
        }
        else if (num >= -50 && num <=-1){
            System.out.println("-50 and -1");
        }
        else {
            System.out.println("0");
        }

        input.close();
    }
}
