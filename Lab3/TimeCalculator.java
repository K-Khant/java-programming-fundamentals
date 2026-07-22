import java.util.Scanner;
//----------Lab 3
//----------(WIN KHANT KO KO 682115510)
//This program is for Time Calculator
public class TimeCalculator {
    public static void main(String[] args) {
        int day;
        int hour;
        int minute;
        int second;
        int user;

        Scanner input = new Scanner(System.in);
        System.out.print("Enter seconds:");
        user = input.nextInt();

        day = user/86400;
        hour = (user % 86400)/3600;
        minute = (user % 3600)/60;
        second = user % 60;

        System.out.println("Days:" +day);
        System.out.println("Hours: " +hour);
        System.out.println("Minutes: " +minute);
        System.out.println("Seconds: " +second);
        input.close();
        }  
    }
