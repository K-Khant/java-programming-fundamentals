package Lab8_1;

public class SumNumber {
    public static void main(String[] args) {
        int sum = 0;
        int evenSum = 0;
        int oddSum = 0;

        for (int i = 1; i <= 100; i++) {
            sum += i;

            if (i % 2 == 0) {
                evenSum += i;
            } else {
                oddSum += i;
            }
        }
        
        System.out.println("The sum of numbers from 1 to 100 is: " + sum);
        System.out.println("The sum of even numbers from 1 to 100 is: " + evenSum);
        System.out.println("The sum of odd numbers from 1 to 100 is: " + oddSum);
    }
}
