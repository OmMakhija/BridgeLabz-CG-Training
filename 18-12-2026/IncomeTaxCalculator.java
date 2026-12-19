import java.util.Scanner;

public class IncomeTaxCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Annual Taxable Income: Rs ");
        double income = scanner.nextDouble();

        double baseTax = calculateBaseTax(income);
        double cess = baseTax * 0.04;
        double totalTax = baseTax + cess;
        double netTakeHome = income - totalTax;

        System.out.printf("Base Tax       : Rs %.2f%n", baseTax);
        System.out.printf("Cess (4%%)      : Rs %.2f%n", cess);
        System.out.printf("Total Tax      : Rs %.2f%n", totalTax);
        System.out.printf("Net Take-Home  : Rs %.2f%n", netTakeHome);

        scanner.close();
    }

    public static double calculateBaseTax(double income) {
        double tax = 0.0;

        if (income > 1200000) {
            tax += (income - 1200000) * 0.15;
            income = 1200000;
        }
        if (income > 700000) {
            tax += (income - 700000) * 0.10;
            income = 700000;
        }
        if (income > 300000) {
            tax += (income - 300000) * 0.05;
        }

        return tax;
    }
}