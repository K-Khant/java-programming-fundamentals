package Lab10_2;

public class SimpleCalculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }

    public double add(double a, double b) {
        return a + b;
    }

    public double add(double a, double b, double c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        SimpleCalculator calc = new SimpleCalculator();
        System.out.println("\nAdding two ints (10 + 20): " + calc.add(10, 20));
        System.out.println("Adding three ints (10 + 20 + 30): " + calc.add(10, 20, 30));
        System.out.println("\nAdding two doubles (5.5 + 4.5): " + calc.add(5.5, 4.5));
        System.out.println("Adding three doubles (1.2 + 2.3 + 3.4): " + calc.add(1.2, 2.3, 3.4));
    }
}
