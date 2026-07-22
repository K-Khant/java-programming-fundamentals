package LabTestRound2;

import java.util.Scanner;

public class Arrayelement {
    public static void main (String[]args){
        Scanner input = new Scanner(System.in);
        double [][] arrays = new double [3][4];
        System.out.println("Enter the array (3 rows, 4 columns): ");
        
        for(int rol = 0; rol < arrays.length; rol++){
            for(int col = 0; col < arrays[0].length; col++){
                arrays[rol][col] = input.nextDouble();
            }
        }

        for(int columnIndex = 0; columnIndex < arrays[0].length; columnIndex++){
            System.out.println("Sum of elements at column " + columnIndex + " is " + sumColumn(arrays, columnIndex));
        }
        input.close();
    }

    public static double sumColumn(double[][] m, int columnIndex){
        double total = 0;
        for (int j = 0; j < m.length; j++) {
            total += m[j][columnIndex];
        }
        return total;
    }
}