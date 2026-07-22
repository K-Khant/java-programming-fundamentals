package Lab10;

public class AreaCalculator {

    // Area of square
    public static double calculateArea(int side) {
        return side * side;
    }

    // Area of rectangle
    public static double calculateArea(double length, double width) {
        return length * width;
    }

    // Area of circle
    public static double calculateArea(double radius) {
        return Math.PI * radius * radius;
    }

    public static void main(String[] args) {
        System.out.println("\nSquare area (side=5): " + calculateArea(5));
        System.out.println("Rectangle area (4.0 x 6.0): " + calculateArea(4.0, 6.0));
        System.out.println("Circle area (r=3): " + calculateArea(3.0));
    }
}
