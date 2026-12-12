package week14;

import java.util.Scanner;

public class WasteBank16 {
    static Scanner sc = new Scanner (System.in);

    static double[] inputDeposits (int n) {
        double[] deposits = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Deposit weight of customer " + ( i + 1) + " (kg): ");
            deposits[i] = sc.nextDouble();
        }
        return deposits;
    }
    static void displayDeposits(double[] deposits) {
        System.out.println("\n----------------- Deposit Data -----------------");
        for (int i = 0; i < deposits.length; i++) {
            System.out.println("Customer " + (i + 1) + deposits[i] + " kg");
        }
    }
    static double totalDeposits(double[] deposits) {
        double total = 0;
        for (int i = 0; i < deposits.length; i++) {
            total += deposits[i];
        }
        return total;
    }
    static double calculateBalance(double weight, double pricePerKg) {
        return weight * pricePerKg;
    }
    static int topDepositor (double[] deposits) {
        int maxIndex = 0;
        for (int i = 1; i < deposits.length; i++) {
            if (deposits[i] > deposits[maxIndex]){
                maxIndex = i;
            }
        }
        return maxIndex;
    }
    public static void main(String[] args) {
        double pricePerKg = 3000;
        System.out.println("=======================================");
        System.out.println("------ Welcome to the Waste Bank ------");
        System.out.println("=======================================");
        System.out.print("Enter the number of customer: ");
        int n = sc.nextInt();

        if (n <= 0){
            System.out.println("The number of customers must be greater than 0.");
            return;
        }

        double[] deposits = inputDeposits(n);
        displayDeposits(deposits);

        System.out.println("---------------------------------------------------");
        System.out.println("\nTotal deposit wight: " + totalDeposits(deposits) + " kg");

        System.out.println("\n---------------- Customer Balance -----------------");
        for (int i = 0; i < n; i++){
            double balance = calculateBalance(deposits[i], pricePerKg);
            System.out.printf("Customer %d: Rp%,.0f%n", i + 1, balance);
        }

        int top = topDepositor(deposits);
        System.out.println("---------------------------------------------------");
        System.out.println("Top depositor: Customer " + (top + 1) + " (" + deposits[top] + " kg)");
        System.out.println("---------------------------------------------------");
        sc.close();
    }
}
