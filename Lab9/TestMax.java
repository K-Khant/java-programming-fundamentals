package Lab9;

public class TestMax {
    public static void main(String[] args) {
        int i = 5;
        int j = 2;
        int k = max(i, j);

        int x = 9;
        int y = 7;
        int z = max(x, y);

        int total = max(k, z);

        System.out.println("The maximum is " + total);
    }

    public static int max(int num1, int num2) {
        int result;
        if (num1 > num2)
            result = num1;
        else
            result = num2;
        return result;
    }
}
