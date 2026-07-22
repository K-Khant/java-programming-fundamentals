package Lab7_1;

import java.util.Scanner;

public class FindingNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number: ");
        int user = input.nextInt();

        int number = 1;

        while (number <= user) {
            if ((number % 5 == 0) ^ (number % 7 == 0)) {
                System.out.print(number + " ");
            }
            if (number % 35 == 0) {
                System.out.println();
            }
            number++;
        }
        System.out.print("\nEnd of number.\n");

        input.close();
    }
}
