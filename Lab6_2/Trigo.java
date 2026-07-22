package Lab6_2;

import java.util.Scanner;

public class Trigo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("1.Sine\n2.Cosine\n3.Tangent\n");
        System.out.println("Enter your choice 1 - 3");
        int choice = input.nextInt();

        System.out.println("Enter the number of degree : ");
        double angle = input.nextDouble();
        double radian = Math.toRadians(angle);

        switch (choice) {

            case 1:
                double sine = Math.sin(radian);
                System.out.println("sin(" + angle + ") = "+ sine);
                break;

            case 2:
                double cosine = Math.cos(radian);
                System.out.println("cos(" + angle + ") = "+ cosine);
                break;

            case 3:
                double tangent = Math.tan(radian);
                System.out.println("tan(" + angle + ") ="+ tangent);
                break;
        
            default:
                System.out.println("Invalid, Please Enter 1-3");
                break;
        }
        input.close();
    }
}
