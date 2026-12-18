
import java.util.Scanner;
public class IncomeTax {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter annual taxable income: ");
        double income = sc.nextDouble();
        double baseTax = 0;
        double cess, totalTax, netIncome;
        if (income <= 300000) {
            baseTax = 0;
        }
        else if (income <= 700000) {
            baseTax = (income - 300000) * 0.05;
        }
        else if (income <= 1200000) {
            baseTax = (400000 * 0.05)
                    + (income - 700000) * 0.10;
        }
        else {
            baseTax = (400000 * 0.05)
                    + (500000 * 0.10)
                    + (income - 1200000) * 0.15;
        }
        cess = baseTax * 0.04;
        totalTax = baseTax + cess;
        netIncome = income - totalTax;
        System.out.printf("Base Tax       : Rs %.2f%n", baseTax);
        System.out.printf("Cess (4%%)      : Rs %.2f%n", cess);
        System.out.printf("Total Tax      : Rs %.2f%n", totalTax);
        System.out.printf("Net Take-Home  : Rs %.2f%n", netIncome);
    }
}
