package week14;

import java.util.Scanner;

public class LaundrySummary16 {
    static Scanner sc = new Scanner(System.in);

    static String[] services;
    static int[] prices;
    static String[] days;

    static void inputSetup() {
        System.out.print("Number of services: ");
        int serviceCount = sc.nextInt();
        System.out.print("Number of days: ");
        int dayCount = sc.nextInt();
        sc.nextLine();

        services = new String[serviceCount];
        prices = new int[serviceCount];
        days = new String[dayCount];

        for (int j = 0; j < dayCount; j++) {
            days[j] = "Day " + (j + 1);
        }
        for (int i = 0; i < serviceCount; i++) {
            System.out.print("Name of service " + (i + 1) + ": ");
            services[i] = sc.nextLine();
            System.out.print("Price per kg: Rp");
            prices[i] = sc.nextInt();
            sc.nextLine();
        }
    }

    static void inputData(int[][] data) {
        System.out.println("=== INPUT LAUNDRY WEIGHT ===");
        for (int i = 0; i < data.length; i++) {
            System.out.println(services[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  " + days[j] + ": ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void displayData(int[][] data) {
        System.out.println("\n=== LAUNDRY DATA ===");
        System.out.printf("%-15s%-12s", "Service", "Price/Kg");
        for (int j = 0; j < days.length; j++) {
            System.out.printf("%8s", days[j]);
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15sRp%-10d", services[i], prices[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%8d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalperService(int[][] data, int serviceIndex) {
        int total = 0;
        for (int j = 0; j < data[serviceIndex].length; j++) {
            total += data[serviceIndex][j];
        }
        return total;
    }

    static void displayHighestService(int[][] data) {
        int maxIndex = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalperService(data, i) > totalperService(data, maxIndex)) {
                maxIndex = i;
            }
        }
        System.out.println("\nService with the highest total weight: " + services[maxIndex]
                + " (" + totalperService(data, maxIndex) + " kg)");
    }

    static int busiestDay(int[][] data) {
        int maxIndex = 0;
        int maxTotal = 0;
        for (int j = 0; j < data[0].length; j++) {
            int total = 0;
            for (int i = 0; i < data.length; i++) {
                total += data[i][j];
            }
            if (total > maxTotal) {
                maxTotal = total;
                maxIndex = j;
            }
        }
        return maxIndex;
    }

    static void displayIncome(int[][] data) {
        System.out.println("\n=== INCOME ===");
        int totalIncome = 0;
        for (int i = 0; i < data.length; i++) {
            int weight = totalperService(data, i);
            int income = weight * prices[i];
            totalIncome += income;
            System.out.printf("%-15s%4d kg x Rp%-7d = Rp%d%n",
                    services[i], weight, prices[i], income);
        }
        System.out.println("Total income: Rp" + totalIncome);
    }

    public static void main(String[] args) {
        inputSetup();
        int[][] data = new int[services.length][days.length];

        inputData(data);
        displayData(data);

        System.out.println("\n=== TOTAL WEIGHT PER SERVICE ===");
        for (int i = 0; i < services.length; i++) {
            System.out.println(services[i] + ": " + totalperService(data, i) + " kg");
        }
        displayHighestService(data);
        System.out.println("Busiest day: " + days[busiestDay(data)]);
        displayIncome(data);
    }
}
