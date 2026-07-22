import java.util.Scanner;
//----------Lab 3
//----------(WIN KHANT KO KO 682115510)
//This program for calculate the area of rectangle
public class Rectangle {
    public static void main(String[] args) {
        double length;
        double width;
        double area;

        Scanner input = new Scanner(System.in);
        System.out.print("Enter length:");
        length = input.nextDouble();
        System.out.print("Enter width:");
        width = input.nextDouble();
        area = length*width;
        System.out.print("The area of regtangle is "+area);
        input.close();
    }
}
