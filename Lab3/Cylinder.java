import java.util.Scanner;
// Lab3
// WIN KHANT KO KO 682115510
// This program calculate the volume of a cylinder
public class Cylinder{
    public static void main(String[] args) {
        double radius;
        double area;
        double length;
        double volume;

        Scanner input = new Scanner(System.in);
        System.out.print("Enter radius:");
        radius=input.nextDouble();
        System.out.print("Enter length:");
        length=input.nextDouble();
        
        area = radius*radius*3.14159;
        volume = area*length;
        System.out.print("The volume of the cylinder is "+ volume);
        input.close();
    }
}
