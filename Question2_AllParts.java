import java.util.Scanner;

public class Question2_AllParts {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int choice;
            
            do {
                System.out.println("\n======== QUESTION TWO MENU ========");
                System.out.println("1. SACCO Investment (For Loop)");
                System.out.println("2. SACCO Investment (While Loop)");
                System.out.println("3. Concave Mirror Focal Length");
                System.out.println("4. Part C: Focal Length = Infinity + Star Pattern");
                System.out.println("0. Exit");
                System.out.print("Choose an option: ");
                choice = input.nextInt();
                
                switch (choice) {
                    case 1 -> saccoForLoop(input);
                    case 2 -> saccoWhileLoop(input);
                    case 3 -> mirrorCalculator(input);
                    case 4 -> partC();
                    case 0 -> System.out.println("Thank you. Program closed.");
                    default -> System.out.println("Invalid choice. Try again.");
                }
                
            } while (choice != 0);
        }
    }

    // PART A: SACCO Investment - For Loop
    public static void saccoForLoop(Scanner input) {
        System.out.print("\nEnter number of SACCO members: ");
        int members = input.nextInt();

        for (int i = 1; i <= members; i++) {
            System.out.println("\nMember " + i);
            System.out.print("Enter principal amount (UGX): ");
            double principal = input.nextDouble();

            System.out.print("Enter time in years: ");
            int time = input.nextInt();

            double rate = 0.05;
            double finalAmount = principal * (1 + rate * time);

            System.out.println("Final Amount: UGX " + finalAmount);
        }
    }

    // PART A: SACCO Investment - While Loop
    public static void saccoWhileLoop(Scanner input) {
        System.out.print("\nEnter number of SACCO members: ");
        int members = input.nextInt();

        int count = 1;
        while (count <= members) {
            System.out.println("\nMember " + count);
            System.out.print("Enter principal amount (UGX): ");
            double principal = input.nextDouble();

            System.out.print("Enter time in years: ");
            int time = input.nextInt();

            double rate = 0.05;
            double finalAmount = principal * (1 + rate * time);

            System.out.println("Final Amount: UGX " + finalAmount);
            count++;
        }
    }

    // PART B: Concave Mirror Focal Length Calculator
    public static void mirrorCalculator(Scanner input) {
        System.out.println("\n--- Concave Mirror Calculator ---");

        System.out.print("Enter image distance v (positive cm): ");
        double v = input.nextDouble();

        System.out.print("Enter object distance u (negative cm): ");
        double u = input.nextDouble();

        double denominator = (1 / v) + (1 / u);
        double f = 1 / denominator;

        System.out.printf("Focal Length: %.2f cm\n", f);

        if (f >= 21.0 && f <= 25.0) {
            System.out.println("Mirror is ACCEPTABLE ✅");
        } else {
            System.out.println("Mirror is NOT acceptable ❌");
        }

        if (Double.isInfinite(f)) {
            System.out.println("Note: Focal length is INFINITY (division by zero).");
        }
    }

    // PART C: Infinity case + Star pattern
    public static void partC() {
        System.out.println("\n--- PART C: Focal Length = INFINITY ---");

        double u = -30;
        double v = 30;

        double denominator = (1 / v) + (1 / u);  // becomes 0
        double f = 1 / denominator;              // division by 0 → Infinity

        System.out.println("u = " + u + ", v = " + v);
        System.out.println("Focal Length: " + f);

        if (Double.isInfinite(f)) {
            System.out.println("Result: Focal length is INFINITY ✅");
        } else {
            System.out.println("Focal length is normal.");
        }

        // Star pattern code analysis
        System.out.println("\n--- PART C: Star Pattern Output ---");

        for (int row = 1; row <= 3; row++) {
            for (int count = 1; count <= (4 - row); count++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println("\nExplanation:");
        System.out.println("Row 1: 3 stars");
        System.out.println("Row 2: 2 stars");
        System.out.println("Row 3: 1 star");
        System.out.println("Pattern printed: Descending stars (*, **, *)");
    }
}