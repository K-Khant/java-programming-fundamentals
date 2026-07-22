import java.util.Scanner;
public class Payroll {
    public static void main(String[] args) {
       //Declare and assign variable in string type

        //Read the String by scanner
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = input.next();

        System.out.print("Enter your work hours: ");
        double work = input.nextDouble();

        System.out.print("Enter your Pay Rate: ");
        double rate = input.nextDouble();

        double fedral = 20.0;
        double state = 9.0;

        double gross = work * rate;
        double fedralwith = gross * fedral /100;
        double statewith = gross * state /100;
        double totaldeduct = fedralwith + statewith;
        double netpay = gross - totaldeduct;

    
        System.out.println("Employee's name : "+name);
        System.out.println("Hours work : "+work +" hour");
        System.out.println("Pay rate : $"+rate);
        System.out.println("Gross Pay : $"+gross);
        System.out.println("Deduction : ");
        System.out.println("      Fedral withholding :$"+fedralwith);
        System.out.println("      State withholding :$"+statewith);
        System.out.println("      Total Deduction :$"+totaldeduct);
        System.out.printf("Net Pay :$%.2f\n", netpay);

        input.close();
    }
}
