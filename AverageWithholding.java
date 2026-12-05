import java.util.Scanner;

public class AverageWithholding {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter weekly income: $");
        double weeklyIncome = input.nextDouble();

        if (weeklyIncome < 0) {
            System.out.println("Weekly income cannot be negative.");
            input.close();
            return;
        }

        double taxRate;
        if (weeklyIncome < 500) {
            taxRate = 0.10;
        } else if (weeklyIncome < 1500) {
            taxRate = 0.15;
        } else if (weeklyIncome < 2500) {
            taxRate = 0.20;
        } else {
            taxRate = 0.30;
        }

        double weeklyWithholding = weeklyIncome * taxRate;
        double takeHomePay = weeklyIncome - weeklyWithholding;

        System.out.printf("Weekly income: $%,.2f%n", weeklyIncome);
        System.out.printf("Tax withholding rate: %.0f%%%n", taxRate * 100);
        System.out.printf("Weekly tax withholding: $%,.2f%n", weeklyWithholding);
        System.out.printf("Weekly take-home pay: $%,.2f%n", takeHomePay);

        input.close();
    }
}
