package Lab1;

public class NestedIfErrors {
    public static void main(String[] args) {
        int score = 75;
        String category = "Science";

        if (score > 60) { // Outer if condition
            System.out.println("Passed the exam.");

            // FIX 1: Use .equals() instead of == to compare String values
            if (category.equals("Math")) {
                System.out.println("Excellent in Math!");
            }

            // FIX 2: Add braces to clearly show intended nesting
            System.out.println("Considered for advanced studies.");

            // FIX 3: This check is redundant or misleading
            // We already know score > 60, and 75 <= 100, so this branch is never true.
            // It's not technically an error, but can confuse logic.
            if (score > 100) {
                System.out.println("Score is too high, possible error.");
            }
        } else {
            System.out.println("Did not pass the exam.");

            // FIX 4: This nested else is commented out and malformed. Remove or fix properly.
            // else {
            //     System.out.println("Further review needed.");
            // }
        }

        int age = 15;
        boolean hasLicense = false;

        // FIX 5: Add braces to clarify the nesting of if-else
        if (age >= 16) {
            if (hasLicense) {
                System.out.println("Can drive legally.");
            } else {
                System.out.println("Cannot drive without a license.");
            }
        } else {
            System.out.println("Too young to drive.");
        }

        System.out.println("End of program.");
    }
}
