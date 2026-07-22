package Lab7_2;

import java.util.Scanner;

public class DecimalBinary {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a decimal number: ");
        int num = scanner.nextInt();

        if (num == 0) {
            System.out.println("Binary: 0");
        } else {
            String binary = "";

            // 3. Use while loop to convert to binary
            while (num > 0) {
                int remainder = num % 2;
                binary = remainder + binary; // Prepend remainder to binary string
                num = num / 2; // Update number
            }

            // 4. Display the binary result
            System.out.println("Binary: " + binary);
        }

        scanner.close();
    }
}
