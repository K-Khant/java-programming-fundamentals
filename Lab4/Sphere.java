import java.util.Scanner;

public class Sphere {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.print("Enter radius: ");
    double radius = input.nextDouble();

    double pi = 3.1416;

    double volume = (4.0 / 3.0) * pi * Math.pow(radius, 3);
    double surface = 4 * pi * Math.pow(radius, 2);

    System.out.printf("Radius : %.2f inches\n", radius);
    System.out.printf("Volume : %.2f cubic inches\n", volume);
    System.out.printf("Surface Area : %.2f square inches\n", surface);

    input.close();
  }
}
 