package Lab1;

// Day 1: Java Basics

// 1. Print Basics
public class HelloWin {
    public static void main(String[] args) {
        // Print on new lines
        System.out.println("Line 1");
        System.out.println("Line 2");

        // Print on the same line
        System.out.print("Hello ");
        System.out.print("World");
        System.out.println(); // move to next line

        // Escape Characters
        System.out.println("Hello\nWorld");
        System.out.println("She said: \"Let's code!\"");

        // Math operations
        System.out.println(5 + 3);      // 8
        System.out.println(10 - 4);     // 6
        System.out.println(2 * 6);      // 12
        System.out.println(9 / 3);      // 3
        System.out.println(10 % 3);     // 1

        // Using variables
        int a = 10;
        int b = 4;
        System.out.println(a + b);      // 14
    }
}

/*
Day 1 Concepts Covered:
1. println vs print
2. Escape characters: \n, \t, \", \\ 
3. Single-line and multi-line comments
4. Basic arithmetic operations: +, -, *, /, %
5. Simple variable usage

Exercises:
- Print your full name using print + println
- Use escape characters to format messages
- Perform and display basic math
*/
