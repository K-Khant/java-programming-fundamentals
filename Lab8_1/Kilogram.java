package Lab8_1;

public class Kilogram {
    public static void main (String[] args) {
        System.out.printf("%-10s %-10s | %-10s %-10s\n", "Kilograms", "pounds", "pounds", "kilograms");

        for (int kg = 1, pound = 20; kg <=199; kg+=2, pound +=5) {
            double pounds = kg * 2.2;
            double kilograms = pound / 2.2;
             System.err.printf("%-10d %-10.2f | %-10d %-10.2f\n", kg, pounds, pound, kilograms);
        }
    }
}
