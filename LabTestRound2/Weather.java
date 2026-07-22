package LabTestRound2;

import java.util.Scanner;

public class Weather {
    public static double averageCity(int[] weather) {
        int sum = 0;
        for (int i = 0; i < weather.length; i++) {
            sum += weather[i];
        }
        return (double) sum / weather.length;
    }

    public static void hottestDay(int[][] weather) {
        int max = weather[0][0];
        int hotDay = 0;
        int hotCIty = 0;
        for (int i = 0; i < weather.length; i++) {
            for (int j = 0; j < weather[i].length; j++) {
                if (weather[i][j] > max) {
                    max = weather[i][j];
                    hotCIty = i;
                    hotDay = j;
                }
            }
        }
        System.out.println("Hottest day across all cities is City " + (hotCIty+1)+"'s Day " + (hotDay +1));
    }

    public static void citiesAbove (int[][] weather) {
        for (int i = 0; i < weather.length; i++) {
            for (int j = 0; j < weather[i].length; j++) {
                if(weather[i][j] >= 35){
                    System.out.println("City above 35 degree C is City "+(i+1));
                    break;
                }
            }
        }
    }

    public static void main(String[] args) {
        int citys = 4;
        int days = 7;
        int[][] weather = new int[citys][days];
        Scanner input = new Scanner(System.in);

        for (int i = 0; i < citys; i++) {
            System.out.println("For city " + (i + 1));
            for (int j = 0; j < days; j++) {
                System.out.println("Enter Temperature for day " + (j + 1));
                weather[i][j] = input.nextInt();
            }
        }
        for (int i = 0; i < citys; i++) {
            double average = averageCity(weather[i]);
            System.out.println("Average temperature for city "+(i+1)+ " :" + average);
        }

        citiesAbove(weather);
        hottestDay(weather);
        input.close();

    }
}