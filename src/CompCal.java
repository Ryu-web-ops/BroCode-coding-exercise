
import java.util.Scanner;

public class CompCal {
    public void compoundint(){
        Scanner sc = new Scanner(System.in);

        double principal;
        double rate;
        int months;
        double amount;
        int years = 12;

        System.out.print("Enter principal: ");
        principal = sc.nextDouble();
        System.out.print("Enter rate: ");
        rate = sc.nextDouble() / 100;
        System.out.print("Enter months compounding interest per year: ");
        months = sc.nextInt();

        double interest = rate / 12 + 1;
        amount = principal * Math.pow (interest, months);
        System.out.println("the number of compounding interest per Month: "+ amount);
        System.out.print("The number of compound interest after 1 year: " + (rate * principal + principal));

        sc.close();
    }
}
