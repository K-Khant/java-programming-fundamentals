package LabTestRound1;
import java.util.Scanner;

public class CoffeeShop {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Are you a member?\n Press 1 for yes\n Press 2 for No\n");
        int member = input.nextInt();

        System.out.print("Enter number of cups: ");
        int number = input.nextInt();

        double price = number * 50;

        if (number <= 0) {
            System.out.println("Wrong Input.");
        }
        else {
            if (member == 1) {
                if (price >= 100) {
                    double discount = price - (price * 5 /100);
                    System.out.println("Order amount before discount: "+ price + " baht");
                    System.out.println("Order amount after discount: "+ discount +" baht");
                }
                else {
                    System.out.println("Order amount: "+ price +" baht");
                }
            }
            else if (member == 2) {
                if (price >= 300) {
                    double discount = price - (price * 5 /100);
                    System.out.println("Order amount before discount: "+ price + " baht");
                    System.out.println("Order amount after discount: "+ discount + " baht");
                }
                else {
                    System.out.println("Order amount: "+ price +" baht");
                }
            }
            else {
                System.out.println("Wrong Input.");
            }
        }
        input.close();
    }
}
