package LabTestRound1;
import java.util.Scanner;

public class EvenOdd {
    public static void main(String [] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter any number: ");
        int user = input.nextInt();

        if (user < 0) {
            System.out.println("Negative");
        }


        else if (user > 0){ if (user % 2 == 0) {
            System.out.println("Even");
        }
        else  {
            System.out.println("Odd");
        }
        System.out.println("P");}

        else {
            System.out.println("zero");
        }
        
        input.close();
    }
}
