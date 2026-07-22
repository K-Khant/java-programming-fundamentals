package Lab6;

import java.util.Scanner;

public class Quadrant {
    public static void main (String[] args) {
        
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter Angel from the Positive :");
            double angle = input.nextDouble();
            
            if (angle > 0 && angle < 90)
                System.out.println("The angle is in Quadrant I.");
            
            else if (angle > 90 && angle < 180)
                System.out.println("The angle is in Quadrant II.");
            
            else if (angle > 180 && angle < 270)
                System.out.println("The angle is in Quadrant III.");
            
            else if (angle > 270 && angle < 360)
                System.out.println("The angle is in Quadrant IV.");
            
            else if (angle == 0 || angle == 90 || angle == 180 || angle == 270 || angle == 360)
                System.out.println("The angle is on the Line.");
            
            else
                System.out.println("Invalid Angle. Enter angle form 0 to 360.");
        }
    }   
}
