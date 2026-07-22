package Lab7_1;

public class ConversionIntoCm {
    public static void main(String[] args) {
        System.out.println("Inches                 Centiemters");

        int inches = 1;
        while (inches < 200) {
            double cm = inches * 2.54;
            System.out.println(inches+ "                       "+cm);
            inches++;
            inches++;
        }
    }
}
