package Lab9;
import java.util.Scanner;

public class TemperatureConverter {
    public static double toCelsius(double f) {
        double c = (f - 32) * 5.0 / 9.0;
        return c;
    }

    public static double toFahrenheit(double c) {
        double f = (9.0 * c) / 5.0 + 32;
        return f;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char choice;

        System.out.println("Enter 'c' → Convert Fahrenheit to Celsius");
        System.out.println("Enter 'f' → Convert Celsius to Fahrenheit");
        System.out.println("Enter 'q' → Quit the program");

        do {
            System.out.print("Choose (c/f/q): ");
            choice = input.next().toLowerCase().charAt(0);

            if (choice == 'q') {
                break;

            } else if (choice == 'c') {
                System.out.print("Enter temperature in Fahrenheit: ");
                double f = input.nextDouble();
                double c = toCelsius(f);
                System.out.printf("%.2f °F = %.2f °C%n", f, c);

            } else if (choice == 'f') {
                System.out.print("Enter temperature in Celsius: ");
                double c = input.nextDouble();
                double f = toFahrenheit(c);
                System.out.printf("%.2f °C = %.2f °F%n", c, f);

            } else {
                System.out.println("Invalid input.");
            }

        } while (true);

        System.out.println("Program Exited.");
        input.close();
    }
}
