import java.util.Scanner;

public class OrbitalVelocityCalculator {
    public static void main(String[] args) {
        // Gravitational constant G in m^3/kg/s^2
        final double G = 6.67430e-11;

        Scanner scanner = new Scanner(System.in);

        // Prompt mass of the body
        System.out.print("Enter the mass of the celestial body (kg): ");
        double mass = scanner.nextDouble();

        // Prompt orbital radius
        System.out.print("Enter the distance from the center of the celestial body to the object, radius (m): ");
        double radius = scanner.nextDouble();

        // Calculate velocity
        double velocity = Math.sqrt((G * mass) / radius);

        // Output the result
        System.out.printf("The orbital velocity is %.2f meters per second.%n", velocity);

        scanner.close();
    }
}
