package Lab9;

import java.util.Scanner;

public class Rectangle {

    public static void rectangle(int width, int height, char symbol) {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                System.out.print(symbol);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a width: ");
        int width = sc.nextInt();

        System.out.print("Enter a height: ");
        int height = sc.nextInt();

        System.out.print("Enter a symbol: ");
        char symbol = sc.next().charAt(0);

        rectangle(width, height, symbol);
        
        sc.close();
    }
}
