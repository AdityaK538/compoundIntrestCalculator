import java.util.*;

public class Main {
    static void main() {
        Scanner scan = new Scanner(System.in);
        double principal;
        double rate;
        int timesCompounded;
        int years;
        double amount;
        System.out.print("enter principal amount:");
        principal = scan.nextDouble();
        System.out.print("enter interest rate:");
        rate = scan.nextDouble()/100;
        System.out.print("enter times compounded:");
        timesCompounded = scan.nextInt();
        System.out.print("enter the amount of years:");
        years = scan.nextInt();
        amount = principal * Math.pow(1 + rate / timesCompounded, timesCompounded * years);
        System.out.printf("The total amount would be: %f", amount);

        scan.close();
    }
}
