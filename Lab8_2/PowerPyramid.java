package Lab8_2;
import java.util.Scanner;

public class PowerPyramid {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter no. of rows 1 to 10: ");
        int rows = input.nextInt();

        for (int i = 0; i < rows; i++) {
            
            for (int j = 0; j < rows - i - 1; j++) {
                System.out.print("    ");
            }

            for (int j = 0; j <= i; j++) {
                int val = (int)Math.pow(2, j);
                System.out.printf("%4d", val);
            }

            for (int j = i - 1; j >= 0; j--) {
                int val = (int)Math.pow(2, j);
                System.out.printf("%4d", val);
            }

            System.out.println();
        }
        input.close();
    }
}
