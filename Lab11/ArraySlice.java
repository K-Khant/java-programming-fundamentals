package Lab11;

import java.util.Arrays;

public class ArraySlice {

    public static int[] subArray(int[] arr, int start, int end) {
        if (end > arr.length || start < 0) {
            System.out.println("Error: Index out of bounds!");
            return null;
        }
        return Arrays.copyOfRange(arr, start, end);
    }

    public static String[] subArray(String[] arr, int start, int end) {
        if (end > arr.length || start < 0) {
            System.out.println("Error: Index out of bounds!");
            return null;
        }
        return Arrays.copyOfRange(arr, start, end);
    }

    public static int[] subArray(int[] arr, int start) {
        if (start > arr.length || start < 0) {
            System.out.println("Error: Index out of bounds!");
            return null;
        }
        return Arrays.copyOfRange(arr, start, arr.length);
    }

    public static String[] subArray(String[] arr, int start) {
        if (start > arr.length || start < 0) {
            System.out.println("Error: Index out of bounds!");
            return null;
        }
        return Arrays.copyOfRange(arr, start, arr.length);
    }

    public static void main(String[] args) {
        int[] numbers = { 10, 20, 30, 40, 50, 60 };
        String[] words = { "alpha", "bravo", "charlie", "delta", "echo" };

        System.out.println("\nOriginal integer array: " + Arrays.toString(numbers));
        System.out.println("Original string array: " + Arrays.toString(words));

        System.out.println("Slice from index 1 to 4: " + Arrays.toString(subArray(numbers, 1, 4)));
        System.out.println("Slice from index 0 to 2: " + Arrays.toString(subArray(words, 0, 2)));

        System.out.println("Slice from index 3 to end: " + Arrays.toString(subArray(numbers, 3)));
        System.out.println("Slice from index 1 to end: " + Arrays.toString(subArray(words, 1)));

        subArray(numbers, 10); // Should print error
    }
}
