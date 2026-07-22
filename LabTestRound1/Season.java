package LabTestRound1;

import java.util.Scanner;

public class Season {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter month 1-12: ");
        int user = input.nextInt();

        String season = "";
        String month = "";
        switch (user) {
            case 12:
            case 1:
            case 2:
                season = "Winter";
        }

        switch (user) {
            case 1:
                month = "january";
                break;

            default:
                System.out.println("invalid");
                break;

        }
        System.out.printf("season: %s, month: %s", season, month);

        input.close();

    }
}
