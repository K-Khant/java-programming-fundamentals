package Lab5;

import java.util.Scanner;

public class Salary {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your working hours: ");
        int hours = input.nextInt();

        double salary;

        if (hours <= 40) {
            salary = hours * 8.0;
            System.out.println("You received $" + salary);
        }
        else {
            int overtimeHours = hours - 40;
            salary = 320 + (overtimeHours * 12.0); 
            System.out.println("You received $" + salary);
        }
        input.close();
    }
}
