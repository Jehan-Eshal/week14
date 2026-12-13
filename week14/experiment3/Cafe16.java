import java.util.Scanner;

public class Cafe16 {
    public static int calculateTotalPriceAttendanceNo(int menuChoice, int itemCount) {
        int[] itemPrices = {15000, 20000, 22000, 12000, 10000, 18000};

        int totalPrice = itemPrices[menuChoice - 1] * itemCount;
        return totalPrice;
    }
    public static int calculateDiscount(int total, String promoCode, boolean isMember) {
    int percent = 0;

    if (promoCode.equals("DISCOUNT50")) {
        percent = 50;
    } else if (promoCode.equals("DISCOUNT30")) {
        percent = 30;
    } else {
        System.out.println("Invalid promo code");
    }

    if (isMember) {
        percent += 10;
    }

    return total * percent / 100; // multiply first, then divide
}
    public static void Menu(String customerName, boolean isMember) {
        System.out.println("Welcome, " + customerName + "!");
        if (isMember) {
            System.out.println("You are a member, enjoy 10% off every purchase!");
        }

        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Menu("Andi", true);

        int grandTotal = 0;

        while (true) {
            System.out.print("\nEnter the menu number you want to order (0 to finish): ");
            int menuChoice = sc.nextInt();

            if (menuChoice == 0) {
                break;
            }
            if (menuChoice < 1 || menuChoice > 6) {
                System.out.println("Menu not available");
                continue;
            }

            System.out.print("Enter the number of items you want to order: ");
            int itemCount = sc.nextInt();

            if (itemCount <= 0) {
                System.out.println("The number of items must be at least 1");
                continue;
            }

            grandTotal += calculateTotalPriceAttendanceNo(menuChoice, itemCount);
        }

        System.out.println("Grand total for your order: Rp" + grandTotal);
    }
}