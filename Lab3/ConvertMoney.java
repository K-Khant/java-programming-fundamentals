import java.util.Scanner;
//----------Lab 3
//----------(WIN KHANT KO KO 682115510)
//This program for calculate the convertion of US to Thai
public class ConvertMoney {
    public static void main(String[] args) {
        double USdollar;
        double ThaiBaht;
        double rate=31.8245;

        Scanner input = new Scanner(System.in);
        System.out.print("Enter USdollar:");
        USdollar = input.nextDouble();
        
        ThaiBaht = USdollar*rate;
        System.out.print("Thai Baht:"+ThaiBaht);
        input.close();
    }
}