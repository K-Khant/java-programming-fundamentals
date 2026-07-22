package Lab8_1;

public class KilogramPounds {
    public static void main(String[] args) {
        
        System.out.printf("%-15s%-15s|    %-15s%-15s\n", "Kilograms", "Pounds", "Pounds", "Kilograms");


        for (int kg = 1, lb = 20; kg <= 199 || lb <= 515; kg += 2, lb += 5) {
            if (kg <= 199)
                System.out.printf("%-15.2f", (double) kg);
            else
                System.out.printf("%-15s", "");

            if (kg <= 199) {
                double convertedkg = kg * 2.20462;
                System.out.printf("%-20.2f", convertedkg);
            }

            if (lb <= 515)
                System.out.printf("%-15.2f", (double) lb);
     
            if (lb <= 515) {
                double convertedlb = lb/2.2;
                System.out.printf("%-20.2f", convertedlb);
            }

            System.out.println();
        }
    }
}