package Lab8_1;

public class Saving {

    public static void main(String[] args) {
        double balance = 1000;
        double rate = 0.01;
        double target = 1000000;

        int months = 0;

        for (months = 0;; months++) {
            if (balance >= target) {
                break;
            }
            balance += balance * rate;
        }

        int years = months / 12;
        int remainingmonths = months % 12;
        System.out.println("Minimum number of years required: " + years + " years and " + remainingmonths + " months.");
    }
}
