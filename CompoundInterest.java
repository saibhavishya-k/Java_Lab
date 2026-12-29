import java.util.Scanner;

public class CompoundInterest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the Principal value:");
        double principal = scanner.nextDouble();

        System.out.println("Enter the annual interest rate (in %):");
        double rate = scanner.nextDouble() / 100.0; // Convert percentage to decimal

        System.out.println("Enter the time in years:");
        int time = scanner.nextInt();

        System.out.println("Enter the number of times interest is compounded per year:");
        int n = scanner.nextInt();

        // Formula: A = P * (1 + r/n)^(n*t)
        double amount = principal * Math.pow(1 + (rate / n), n * time);
        double interest = amount - principal;

        System.out.println("The total amount is: " + amount);
        System.out.println("The compound interest earned is: " + interest);

        scanner.close();
    }
}

