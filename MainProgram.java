import java.util.Scanner;

public class MainProgram {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("========== MENU ==========");
            System.out.println("1. Array Examples");
            System.out.println("2. Baby Feeding Schedule");
            System.out.println("3. Telecom Billing System");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch(choice) {
                case 1 -> showArrayExamples();
                case 2 -> babyFeedingSchedule();
                case 3 -> telecomBillingSystem();
                case 0 -> System.out.println("Program ended.");
                default -> System.out.println("Invalid choice. Please try again.");
            }

            System.out.println();

        } while(choice != 0);
    }

    // Part A: Arrays
    public static void showArrayExamples() {
        // Single dimensional array
        int[] marks = {70, 85, 90, 60, 75};

        System.out.println("Single Dimensional Array:");
        for (int i = 0; i < marks.length; i++) {
            System.out.println("Mark " + (i+1) + ": " + marks[i]);
        }1

        // Multi-dimensional array
        int[][] table = {
            {1, 2, 3},
            {4, 5, 6}
        };

        System.out.println("\nMulti Dimensional Array:");
        for (int[] table1 : table) {
            for (int j = 0; j < table1.length; j++) {
                System.out.print(table1[j] + " ");
            }
            System.out.println();
        }
    }

    // Part B: Baby Feeding Program
    public static void babyFeedingSchedule() {
        double porridge = 2.0; // in liters
        double milk = 2.0;     // in liters
        double halfCup = 0.5;  // porridge per feed
        double fullCup = 1.0;  // milk per feed

        int totalTime = 0; // in minutes

        while (porridge >= halfCup || milk >= fullCup) {
            if (porridge >= halfCup) {
                porridge -= halfCup;
                totalTime += 45;
                System.out.println("Baby fed porridge. Remaining porridge: " + porridge + " L");
            }

            if (milk >= fullCup) {
                milk -= fullCup;
                totalTime += 30;
                System.out.println("Baby fed milk. Remaining milk: " + milk + " L");
            }
        }

        System.out.println("\nTotal time to finish all porridge and milk: " + totalTime + " minutes");
    }

    // Part C: Telecom Billing
    public static void telecomBillingSystem() {
        double airtimeLoaded = 10000;
        double tax = 0.10;
        int callDurationSeconds = 5 * 60; // 5 minutes
        int costPerSecond = 200;

        double afterTax = airtimeLoaded - (airtimeLoaded * tax);
        double callCost = callDurationSeconds * costPerSecond;
        double remainingBalance = afterTax - callCost;

        System.out.println("Airtime loaded: UGX " + airtimeLoaded);
        System.out.println("Tax (10%): UGX " + (airtimeLoaded * tax));
        System.out.println("Airtime after tax: UGX " + afterTax);
        System.out.println("Call duration: " + callDurationSeconds + " seconds");
        System.out.println("Call cost: UGX " + callCost);
        System.out.println("Remaining balance: UGX " + remainingBalance);
    }
}
