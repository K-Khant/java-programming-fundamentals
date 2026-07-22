package Lab5;

import java.util.Scanner;

public class Temperature {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println ("To convert Fahrenheit to Celsius, ENTER c");
        System.out.println ("To convert Celsius to Fahrenheit, ENTER f");
        char user = input.next().charAt(0);

        if (user == 'c'){
            System.out.print ("Enter Fahrenheit: " );
            double Fahren = input.nextDouble();

            double Result1 = (Fahren-32)*5.0/9.0;
            System.out.printf("Temperature in Celsius :%.2fC\n ", Result1);
        }

        else if (user == 'f'){
            System.out.print ("Enter Celsius: ");
            double Celsi = input.nextDouble();

            double Result2 = ((9.0*Celsi)/5.0 + 32);
            System.out.printf("Temperature in Fahrenheit %.2fF\n ", Result2);
        }
        else
            System.out.print ("ERROR, Enter c or f");

        input.close();
        }
    }
