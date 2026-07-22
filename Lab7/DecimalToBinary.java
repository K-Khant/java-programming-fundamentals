package Lab7;

import java.util.Scanner;

public class DecimalToBinary {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a decimal number: ");
        int num = input.nextInt();

        if(num == 0) {
            System.out.println("Binary :0");
        } else {
            String binary = "";
            while (num > 0) {
                binary = (num%2)+binary;
                num = num/2;
            }
        System.out.println("Binary" + binary);

        }
    }
}
// public class DecimalToBinary {
//     public static void main (String[] args){
//         Scanner input = new Scanner(System.in);
//         System.out.print("Enter a decimal number: ");
//         int num = input.nextInt();

//         if (num == 0) {
//             System.out.println("Binary = 0");
//         } else {
//             String binary = "";
//             while (num > 0) {
//                 int remainder = num % 2;
//                 binary = remainder + binary;
//                 num = num /2;
//             }
//             System.out.println("Binary: " + binary);
//         }
//         input.close();

//     }

// }
